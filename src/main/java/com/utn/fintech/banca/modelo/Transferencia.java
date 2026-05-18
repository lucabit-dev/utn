package com.utn.fintech.banca.modelo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transferencias")
@Schema(description = "Registro de una transferencia entre cuentas")
public class Transferencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador de la transferencia", example = "10")
    private Long id;

    @Column(nullable = false, length = 22)
    @Schema(description = "Cuenta origen", example = "0000123456789012345678")
    private String cuentaOrigen;

    @Column(nullable = false, length = 22)
    @Schema(description = "Cuenta destino", example = "0000987654321098765432")
    private String cuentaDestino;

    @Column(nullable = false)
    @Schema(description = "Monto transferido", example = "2500.00")
    private BigDecimal monto;

    @Column(nullable = false)
    @Schema(description = "Fecha y hora de la operación")
    private LocalDateTime fechaHora;

    @Column(nullable = false, length = 30)
    @Schema(description = "Estado de la transferencia", example = "COMPLETADA")
    private String estado;

    @Column(length = 200)
    @Schema(description = "Concepto o motivo de la transferencia", example = "Pago de alquiler")
    private String concepto;

    public Transferencia() {
    }

    public Transferencia(String cuentaOrigen, String cuentaDestino, BigDecimal monto,
                         LocalDateTime fechaHora, String estado, String concepto) {
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.monto = monto;
        this.fechaHora = fechaHora;
        this.estado = estado;
        this.concepto = concepto;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }
}
