package com.cefet.banco.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "tb_historico")
public class Historico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "id_conta", nullable = false)
    private Conta conta;

    @Column(name = "data_acesso", nullable = false)
    private LocalDate dataAcesso;

    @Column(name = "ip_acesso", nullable = false)
    private String ipAcesso;

    public Historico() {
    }

    public Historico(Long id, Conta conta, LocalDate dataAcesso, String ipAcesso) {
        this.id = id;
        this.conta = conta;
        this.dataAcesso = dataAcesso;
        this.ipAcesso = ipAcesso;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Conta getConta() {
        return conta;
    }

    public void setConta(Conta conta) {
        this.conta = conta;
    }

    public LocalDate getDataAcesso() {
        return dataAcesso;
    }

    public void setDataAcesso(LocalDate dataAcesso) {
        this.dataAcesso = dataAcesso;
    }

    public String getIpAcesso() {
        return ipAcesso;
    }

    public void setIpAcesso(String ipAcesso) {
        this.ipAcesso = ipAcesso;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        result = prime * result + ((conta == null) ? 0 : conta.hashCode());
        result = prime * result + ((dataAcesso == null) ? 0 : dataAcesso.hashCode());
        result = prime * result + ((ipAcesso == null) ? 0 : ipAcesso.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Historico other = (Historico) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        if (conta == null) {
            if (other.conta != null)
                return false;
        } else if (!conta.equals(other.conta))
            return false;
        if (dataAcesso == null) {
            if (other.dataAcesso != null)
                return false;
        } else if (!dataAcesso.equals(other.dataAcesso))
            return false;
        if (ipAcesso == null) {
            if (other.ipAcesso != null)
                return false;
        } else if (!ipAcesso.equals(other.ipAcesso))
            return false;
        return true;
    }

    
    
    
}