package com.utn.fintech.banca.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Schema(description = "Datos necesarios para realizar una transferencia")
public class SolicitudTransferencia {

    @NotBlank(message = "La cuenta origen es obligatoria")
    @Size(min = 22, max = 22, message = "El número de cuenta debe tener 22 caracteres")
    @Schema(description = "CBU de la cuenta origen", example = "0000123456789012345678")
    private String cuentaOrigen;

    @NotBlank(message = "La cuenta destino es obligatoria")
    @Size(min = 22, max = 22, message = "El número de cuenta debe tener 22 caracteres")
    @Schema(description = "CBU de la cuenta destino", example = "0000987654321098765432")
    private String cuentaDestino;

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto debe ser mayor a cero")
    @Schema(description = "Monto a transferir", example = "1500.75")
    private BigDecimal monto;

    @Size(max = 200, message = "El concepto no puede superar 200 caracteres")
    @Schema(description = "Concepto de la operación", example = "Pago de servicios")
    private String concepto;

    public String getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(String cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public String getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(String cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }
}
