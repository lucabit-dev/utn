package com.utn.fintech.banca.servicio;

import com.utn.fintech.banca.dto.SolicitudCuenta;
import com.utn.fintech.banca.modelo.Cuenta;
import com.utn.fintech.banca.repositorio.CuentaRepositorio;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class CuentaServicio {

    private final CuentaRepositorio cuentaRepositorio;

    public CuentaServicio(CuentaRepositorio cuentaRepositorio) {
        this.cuentaRepositorio = cuentaRepositorio;
    }

    public List<Cuenta> listarTodas() {
        return cuentaRepositorio.findAll();
    }

    public Cuenta obtenerPorId(Long id) {
        return cuentaRepositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la cuenta con id " + id));
    }

    public Cuenta obtenerPorNumero(String numeroCuenta) {
        return cuentaRepositorio.findByNumeroCuenta(numeroCuenta)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No se encontró la cuenta " + numeroCuenta));
    }

    @Transactional
    public Cuenta crear(SolicitudCuenta solicitud) {
        String numero = solicitud.getNumeroCuenta();
        if (numero == null || numero.isBlank()) {
            numero = generarNumeroCuenta();
        } else if (cuentaRepositorio.findByNumeroCuenta(numero).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El número de cuenta ya existe");
        }

        Cuenta cuenta = new Cuenta(
                numero,
                solicitud.getTitular(),
                solicitud.getSaldoInicial(),
                solicitud.getTipoCuenta()
        );
        return cuentaRepositorio.save(cuenta);
    }

    @Transactional
    public Cuenta actualizarSaldo(String numeroCuenta, BigDecimal monto) {
        Cuenta cuenta = obtenerPorNumero(numeroCuenta);
        BigDecimal nuevoSaldo = cuenta.getSaldo().add(monto);
        if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Saldo insuficiente en la cuenta " + numeroCuenta);
        }
        cuenta.setSaldo(nuevoSaldo);
        return cuentaRepositorio.save(cuenta);
    }

    private String generarNumeroCuenta() {
        String numero;
        do {
            numero = String.format("%022d", ThreadLocalRandom.current().nextLong(0, 1_000_000_000_000_000_000L));
        } while (cuentaRepositorio.findByNumeroCuenta(numero).isPresent());
        return numero;
    }
}
