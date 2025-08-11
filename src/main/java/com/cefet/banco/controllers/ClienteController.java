package com.cefet.banco.controllers;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.cefet.banco.dto.ClienteDTO;
import com.cefet.banco.dto.ContaDTO;
import com.cefet.banco.services.ClienteService;
import com.cefet.banco.services.ContaService;

@RestController
@RequestMapping("/clientes")
public class ClienteController {
    
    @Autowired
    private ClienteService clienteService;

    @Autowired
    private ContaService contaService;

    @GetMapping("/{id}") 
    public ResponseEntity<ClienteDTO> findById(@PathVariable Long id) { 
        ClienteDTO clienteDTO = clienteService.findById(id); 
        return ResponseEntity.ok(clienteDTO); 
    } 

     @GetMapping 
    public ResponseEntity<List<ClienteDTO>> findAll() { 
        List<ClienteDTO> clientes = clienteService.findAll(); 
        return ResponseEntity.ok(clientes); 
    } 

     @PostMapping 
    public ResponseEntity<ClienteDTO> create(@RequestBody ClienteDTO clienteDTO) { 
        ClienteDTO clienteNovo = clienteService.insert(clienteDTO); 
        return ResponseEntity.status(201).body(clienteNovo); 
    } 

    /* 

    @PutMapping("/{id}") 
    public ResponseEntity<ClienteDTO> update(@PathVariable Long id, @RequestBody ClienteDTO clienteDTO) { 
        ClienteDTO clienteAtualizado = clienteService.update(id, clienteDTO); 
        return ResponseEntity.ok(clienteAtualizado); 
    }
    
    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> delete(@PathVariable Long id) { 
        clienteService.delete(id); 
        return ResponseEntity.noContent().build(); 
    }

    */

    @GetMapping("/existe")
    public ResponseEntity<Boolean> existsByCpf(@RequestParam String cpf){
        Boolean resultado = clienteService.existsByCpf(cpf);
        return ResponseEntity.ok(resultado);
    }

    @GetMapping("/{id}/contas")
    public ResponseEntity<List<ContaDTO>> listarContasDoCliente(@PathVariable Long id){
        List<ContaDTO> contas = contaService.buscarPorCliente(id);
        return ResponseEntity.ok(contas);
    }

}