package com.cefet.banco.dto;

import com.cefet.banco.entities.Cliente;
import com.cefet.banco.entities.NivelAcesso;
import com.fasterxml.jackson.annotation.JsonProperty;

public class ClienteDTO {
    private Long id;
    private String nome;
    private String email;
    private String cpf;
    private String telefone;
    private String login;
    // Impede que a Senha seja exposta
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String senha;
    private NivelAcesso nivelAcesso;
    private String urlImagem;

    public ClienteDTO() {
    }

    public ClienteDTO(Cliente cliente) {
        this.id = cliente.getId();
        this.nome =cliente.getNome();
        this.email = cliente.getEmail();
        this.cpf = cliente.getCpf();
        this.telefone = cliente.getTelefone();
        this.login = cliente.getLogin();
        this.senha = cliente.getSenha();
        this.nivelAcesso = cliente.getNivelAcesso();
        this.urlImagem = cliente.getUrlImagem();
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getCpf() {
        return cpf;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public NivelAcesso getNivelAcesso() {
		return nivelAcesso;
	}

	public String getUrlImagem() {
		return urlImagem;
	}  	

}