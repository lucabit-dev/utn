package com.utn.fintech.banca.controlador;

import com.utn.fintech.banca.dto.SolicitudTransferencia;
import com.utn.fintech.banca.modelo.Transferencia;
import com.utn.fintech.banca.servicio.TransferenciaServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/transferencias")
@Tag(name = "Transferencias", description = "Operaciones de transferencia entre cuentas")
public class TransferenciaControlador {

    private final TransferenciaServicio transferenciaServicio;

    public TransferenciaControlador(TransferenciaServicio transferenciaServicio) {
        this.transferenciaServicio = transferenciaServicio;
    }

    @GetMapping
    @Operation(summary = "Listar transferencias", description = "Devuelve el historial completo de transferencias")
    public List<Transferencia> listar() {
        return transferenciaServicio.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener transferencia por ID")
    public Transferencia obtenerPorId(@PathVariable Long id) {
        return transferenciaServicio.obtenerPorId(id);
    }

    @GetMapping("/cuenta/{numeroCuenta}")
    @Operation(summary = "Listar transferencias de una cuenta",
            description = "Muestra transferencias donde la cuenta participa como origen o destino")
    public List<Transferencia> listarPorCuenta(
            @Parameter(description = "CBU de la cuenta", example = "0000123456789012345678")
            @PathVariable String numeroCuenta) {
        return transferenciaServicio.listarPorCuenta(numeroCuenta);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Realizar transferencia",
            description = "Transfiere fondos entre dos cuentas existentes")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Transferencia completada"),
            @ApiResponse(responseCode = "400", description = "Datos inválidos o saldo insuficiente"),
            @ApiResponse(responseCode = "404", description = "Cuenta no encontrada")
    })
    public Transferencia realizar(@Valid @RequestBody SolicitudTransferencia solicitud) {
        return transferenciaServicio.realizar(solicitud);
    }
}
