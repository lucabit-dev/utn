package com.utn.fintech.banca.controlador;

import com.utn.fintech.banca.dto.SolicitudCuenta;
import com.utn.fintech.banca.modelo.Cuenta;
import com.utn.fintech.banca.servicio.CuentaServicio;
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
@RequestMapping("/api/cuentas")
@Tag(name = "Cuentas", description = "Operaciones sobre cuentas bancarias")
public class CuentaControlador {

    private final CuentaServicio cuentaServicio;

    public CuentaControlador(CuentaServicio cuentaServicio) {
        this.cuentaServicio = cuentaServicio;
    }

    @GetMapping
    @Operation(summary = "Listar cuentas", description = "Devuelve todas las cuentas registradas en el sistema")
    public List<Cuenta> listar() {
        return cuentaServicio.listarTodas();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener cuenta por ID", description = "Consulta una cuenta por su identificador interno")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Cuenta encontrada"),
            @ApiResponse(responseCode = "404", description = "Cuenta no encontrada")
    })
    public Cuenta obtenerPorId(
            @Parameter(description = "ID de la cuenta", example = "1")
            @PathVariable Long id) {
        return cuentaServicio.obtenerPorId(id);
    }

    @GetMapping("/numero/{numeroCuenta}")
    @Operation(summary = "Obtener cuenta por número", description = "Consulta una cuenta por su CBU")
    public Cuenta obtenerPorNumero(
            @Parameter(description = "Número de cuenta de 22 dígitos")
            @PathVariable String numeroCuenta) {
        return cuentaServicio.obtenerPorNumero(numeroCuenta);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear cuenta", description = "Da de alta una nueva cuenta bancaria")
    public Cuenta crear(@Valid @RequestBody SolicitudCuenta solicitud) {
        return cuentaServicio.crear(solicitud);
    }
}
