package com.cefet.banco.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cefet.banco.entities.Lancamento;

public interface LancamentoRepository extends JpaRepository <Lancamento, Long> {
    // Listar Lançamentos de uma Conta
    List<Lancamento> findByContaId(Long contaId);
}