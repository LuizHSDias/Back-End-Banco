package com.cefet.banco.dto;

import com.cefet.banco.entities.Cliente;

public class ClienteMinDTO {
    private Long id;
    private String nome;

    public ClienteMinDTO() {

    }

    public ClienteMinDTO(Cliente cliente){
        this.id = cliente.getId();
        this.nome = cliente.getNome();
    }

    public Long getId() {
		return id;
	}

	public String getNome() {
		return nome;
	}
    
}