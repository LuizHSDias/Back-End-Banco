package com.cefet.banco.dto;

import java.math.BigDecimal;

import com.cefet.banco.entities.Cliente;
import com.cefet.banco.entities.Conta;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class ContaDTO {
    private Long id;

    @Pattern(regexp = "^[A-Z]{2}-\\d{6}$", message = "Formato inválido. Use AA-999999.")
    private String numero;

    private BigDecimal saldo;

    private BigDecimal limiteCredito;

    private String chavePix;

    @NotNull(message = "Cliente é obrigatório")
    private Cliente cliente;

    public ContaDTO() {
        this.saldo = BigDecimal.ZERO;
        this.limiteCredito = BigDecimal.ZERO;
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

    public BigDecimal getSaldo() {
        return saldo;
    }

    public BigDecimal getLimiteCredito() {
        return limiteCredito;
    }

    public String getChavePix() {
        return chavePix;
    }

    public Cliente getCliente() {
        return cliente;
    }


}
