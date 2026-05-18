package com.utn.fintech.banca.config;

import com.utn.fintech.banca.modelo.Cuenta;
import com.utn.fintech.banca.repositorio.CuentaRepositorio;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DatosIniciales {

    @Bean
    CommandLineRunner cargarCuentasDemo(CuentaRepositorio cuentaRepositorio) {
        return args -> {
            if (cuentaRepositorio.count() > 0) {
                return;
            }
            cuentaRepositorio.save(new Cuenta(
                    "0000123456789012345678",
                    "María González",
                    new BigDecimal("25000.00"),
                    "CAJA_AHORRO"
            ));
            cuentaRepositorio.save(new Cuenta(
                    "0000987654321098765432",
                    "Carlos Rodríguez",
                    new BigDecimal("18000.50"),
                    "CUENTA_CORRIENTE"
            ));
        };
    }
}
