package com.cefet.banco.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cefet.banco.entities.Conta;

public interface ContaRepository extends JpaRepository <Conta, Long> {

    // Listar Contas de um Cliente. 
    List<Conta> findByClienteId(Long clienteId);

    // Verificação Otimizada para Número e Chave Pix. 
    boolean existsByNumero(String numero);
    boolean existsByChavePix(String chavePix);

    // Busca por Número da Conta
    Optional<Conta> findByNumero(String numero);

    // Busca por Chave Pix 
    Optional<Conta> findByChavePix(String chavePix);
}