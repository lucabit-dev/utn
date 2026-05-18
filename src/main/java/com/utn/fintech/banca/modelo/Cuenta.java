package com.utn.fintech.banca.modelo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "cuentas")
@Schema(description = "Cuenta bancaria de un cliente")
public class Cuenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "Identificador interno de la cuenta", example = "1")
    private Long id;

    @Column(nullable = false, unique = true, length = 22)
    @Schema(description = "Número de cuenta (CBU simulado)", example = "0000123456789012345678")
    private String numeroCuenta;

    @Column(nullable = false)
    @Schema(description = "Titular de la cuenta", example = "María González")
    private String titular;

    @Column(nullable = false)
    @Schema(description = "Saldo disponible en pesos argentinos", example = "15000.50")
    private BigDecimal saldo;

    @Column(nullable = false, length = 20)
    @Schema(description = "Tipo de cuenta", example = "CAJA_AHORRO")
    private String tipoCuenta;

    public Cuenta() {
    }

    public Cuenta(String numeroCuenta, String titular, BigDecimal saldo, String tipoCuenta) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
        this.tipoCuenta = tipoCuenta;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void setNumeroCuenta(String numeroCuenta) {
        this.numeroCuenta = numeroCuenta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public BigDecimal getSaldo() {
        return saldo;
    }

    public void setSaldo(BigDecimal saldo) {
        this.saldo = saldo;
    }

    public String getTipoCuenta() {
        return tipoCuenta;
    }

    public void setTipoCuenta(String tipoCuenta) {
        this.tipoCuenta = tipoCuenta;
    }
}
