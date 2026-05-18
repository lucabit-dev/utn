package com.utn.fintech.banca.servicio;

import com.utn.fintech.banca.dto.SolicitudTransferencia;
import com.utn.fintech.banca.modelo.Transferencia;
import com.utn.fintech.banca.repositorio.TransferenciaRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class TransferenciaServicio {

    private final TransferenciaRepositorio transferenciaRepositorio;
    private final CuentaServicio cuentaServicio;

    public TransferenciaServicio(TransferenciaRepositorio transferenciaRepositorio, CuentaServicio cuentaServicio) {
        this.transferenciaRepositorio = transferenciaRepositorio;
        this.cuentaServicio = cuentaServicio;
    }

    public List<Transferencia> listarTodas() {
        return transferenciaRepositorio.findAll();
    }

    public Transferencia obtenerPorId(Long id) {
        return transferenciaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la transferencia con id " + id));
    }

    public List<Transferencia> listarPorCuenta(String numeroCuenta) {
        cuentaServicio.obtenerPorNumero(numeroCuenta);
        return transferenciaRepositorio.findByCuentaOrigenOrCuentaDestino(numeroCuenta, numeroCuenta);
    }

    @Transactional
    public Transferencia realizar(SolicitudTransferencia solicitud) {
        if (solicitud.getCuentaOrigen().equals(solicitud.getCuentaDestino())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cuenta origen y destino deben ser distintas");
        }

        cuentaServicio.obtenerPorNumero(solicitud.getCuentaOrigen());
        cuentaServicio.obtenerPorNumero(solicitud.getCuentaDestino());

        cuentaServicio.actualizarSaldo(solicitud.getCuentaOrigen(), solicitud.getMonto().negate());
        cuentaServicio.actualizarSaldo(solicitud.getCuentaDestino(), solicitud.getMonto());

        Transferencia transferencia = new Transferencia(
                solicitud.getCuentaOrigen(),
                solicitud.getCuentaDestino(),
                solicitud.getMonto(),
                LocalDateTime.now(),
                "COMPLETADA",
                solicitud.getConcepto()
        );
        return transferenciaRepositorio.save(transferencia);
    }
}
