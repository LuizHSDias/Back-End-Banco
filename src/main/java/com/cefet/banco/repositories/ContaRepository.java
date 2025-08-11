package com.cefet.banco.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cefet.banco.entities.Conta;

public interface ContaRepository extends JpaRepository <Conta, Long> {

    // Listar Contas de um Cliente. 
    List<Conta> findByClienteId(Long clienteId);
    
    boolean existsByNumero(String numero);
    
    boolean existsByChavePix(String chavePix);
}