package com.cefet.banco.dto;

import com.cefet.banco.entities.Cliente;
import com.cefet.banco.entities.Conta;

public class ContaDTO {
    private Long id;
    private String numero;
    private Double saldo;
    private Double limiteCredito;
    private String chavePix;
    private Cliente cliente;

    public ContaDTO() {
    }

    public ContaDTO(Conta conta){
        this.id = conta.getId();
        this.numero = conta.getNumero();
        this.saldo = conta.getSaldo();
        this.limiteCredito = conta.getLimiteCredito();
        this.chavePix = conta.getChavePix();
        this.cliente = conta.getCliente();
    }

    public Long getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public Double getSaldo() {
        return saldo;
    }

    public Double getLimiteCredito() {
        return limiteCredito;
    }

    public String getChavePix() {
        return chavePix;
    }

    public Cliente getCliente() {
        return cliente;
    }


}
