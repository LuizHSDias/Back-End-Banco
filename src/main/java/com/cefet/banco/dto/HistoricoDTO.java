package com.cefet.banco.dto;

import java.time.LocalDate;

import com.cefet.banco.entities.Conta;
import com.cefet.banco.entities.Historico;

public class HistoricoDTO {
    private Long id;
    private Conta conta;
    private LocalDate dataAcesso; 
    private String ipAcesso;

    public HistoricoDTO() {
    }

    public HistoricoDTO(Historico historico){
        this.id = historico.getId();
        this.conta = historico.getConta();
        this.dataAcesso = historico.getDataAcesso();
        this.ipAcesso = historico.getIpAcesso();
    }

    public Long getId() {
        return id;
    }

    public Conta getConta() {
        return conta;
    }

    public LocalDate getDataAcesso() {
        return dataAcesso;
    }

    public String getIpAcesso() {
        return ipAcesso;
    }

}