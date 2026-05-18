package com.utn.fintech.banca.repositorio;

import com.utn.fintech.banca.modelo.Transferencia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TransferenciaRepositorio extends JpaRepository<Transferencia, Long> {

    List<Transferencia> findByCuentaOrigenOrCuentaDestino(String cuentaOrigen, String cuentaDestino);
}
