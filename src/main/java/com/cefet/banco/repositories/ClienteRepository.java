package com.cefet.banco.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.cefet.banco.entities.Cliente;

public interface ClienteRepository extends JpaRepository <Cliente, Long> {
    
    boolean existsByCpf(String cpf);

    Optional<Cliente> findByCpf(String cpf);
}