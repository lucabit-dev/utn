package com.utn.fintech.banca.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Datos para dar de alta una nueva cuenta")
public class SolicitudCuenta {

    @NotBlank(message = "El titular es obligatorio")
    @Schema(description = "Nombre del titular", example = "Juan Pérez")
    private String titular;

    @NotNull(message = "El saldo inicial es obligatorio")
    @DecimalMin(value = "0.00", message = "El saldo inicial no puede ser negativo")
    @Schema(description = "Saldo inicial de la cuenta", example = "5000.00")
    private BigDecimal saldoInicial;

    @NotBlank(message = "El tipo de cuenta es obligatorio")
    @Schema(description = "Tipo de cuenta: CAJA_AHORRO o CUENTA_CORRIENTE", example = "CAJA_AHORRO")
    private String tipoCuenta;

    @Size(min = 22, max = 22, message = "El número de cuenta debe tener 22 caracteres")
    @Schema(description = "CBU opcional; si no se envía se genera automáticamente")
    private String numeroCuenta;

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public BigDecimal getSaldoInicial() {
        return saldoInicial;
    }

    public void setSaldoInicial(BigDecimal saldoInicial) {
        this.saldoInicial = saldoInicial;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }
}
