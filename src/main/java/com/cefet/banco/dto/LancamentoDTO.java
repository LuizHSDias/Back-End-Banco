package com.cefet.banco.dto;

import com.cefet.banco.entities.Conta;
import com.cefet.banco.entities.Lancamento;
import com.cefet.banco.entities.OperacaoLancamento;
import com.cefet.banco.entities.TipoLancamento;

public class LancamentoDTO {

    private Long id;
    private Double valor;
    private TipoLancamento tipoLancamento;
    private OperacaoLancamento operacaoLancamento;
    private Conta conta;

    public LancamentoDTO() {
    }

    public LancamentoDTO(Lancamento lancamento){
        this.id = lancamento.getId();
        this.valor = lancamento.getValor();
        this.tipoLancamento = lancamento.getTipo();
        this.operacaoLancamento = lancamento.getOperacao();
        this.conta = lancamento.getConta();
    }

    public Long getId() {
        return id;
    }

    public Double getValor() {
        return valor;
    }

    public TipoLancamento getTipoLancamento() {
        return tipoLancamento;
    }

    public OperacaoLancamento getOperacaoLancamento() {
        return operacaoLancamento;
    }

    public Conta getConta() {
        return conta;
    }
    
}