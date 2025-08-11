package com.cefet.banco.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cefet.banco.entities.Historico;

public interface HistoricoRepository extends JpaRepository <Historico, Long> {
    // Listar Históricos de uma Conta 
    List<Historico> findByContaId(Long contaId);
}