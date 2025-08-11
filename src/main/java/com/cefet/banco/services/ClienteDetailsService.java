package com.cefet.banco.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.cefet.banco.entities.Cliente;
import com.cefet.banco.repositories.ClienteRepository;
import com.cefet.banco.security.ClienteDetails;

@Service
public class ClienteDetailsService implements UserDetailsService {
     @Autowired
    private ClienteRepository clienteRepository;

    @Override
    public ClienteDetails loadUserByUsername(String cpf) throws UsernameNotFoundException {
        Cliente cliente = clienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + cpf));
        return new ClienteDetails(cliente);
    }
}
