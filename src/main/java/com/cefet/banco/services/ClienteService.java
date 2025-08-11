package com.cefet.banco.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.cefet.banco.dto.ClienteDTO;
import com.cefet.banco.entities.Cliente;
import com.cefet.banco.repositories.ClienteRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
	private PasswordEncoder passwordEncoder;

    public ClienteService(){

    }

    
     // Buscar todos 
    public List<ClienteDTO> findAll(){ 
        List<Cliente> listaCliente = clienteRepository.findAll(); 
        return listaCliente.stream().map(ClienteDTO::new).toList(); 
    } 

    // Buscar por ID 
    public ClienteDTO findById(Long id) { 
        Cliente cliente = clienteRepository.findById(id) 
                .orElseThrow(() -> new EntityNotFoundException("Tipo não encontrado com ID: " + id)); 
        return new ClienteDTO(cliente); 
    } 

     // Inserir Cliente 
    public ClienteDTO insert(ClienteDTO clienteDTO) { 

        
		// Verifica se já existe cpf
		if (clienteRepository.existsByCpf(clienteDTO.getLogin())) {
			throw new IllegalArgumentException("Cpf já está em uso.");
		}

        Cliente cliente = new Cliente(); 

        cliente.setNome(clienteDTO.getNome());
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setTelefone(clienteDTO.getTelefone());
        cliente.setLogin(clienteDTO.getLogin());
		cliente.setSenha(passwordEncoder.encode(clienteDTO.getSenha()));
		cliente.setNivelAcesso(clienteDTO.getNivelAcesso());
		cliente.setUrlImagem(clienteDTO.getUrlImagem());
        
        Cliente clienteSalvo = clienteRepository.save(cliente); 
        return new ClienteDTO(clienteSalvo); 
    } 

     //Atualizar Usuário  
    public ClienteDTO update(Long id, ClienteDTO clienteDTO) { 
        Cliente cliente = clienteRepository.findById(id) 
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com ID: " + id)); 
 
        // Garante que o cpf não seja alterado, caso seja informado
        if (clienteDTO.getCpf() != null && !cliente.getCpf().equals(clienteDTO.getCpf())){
            throw new IllegalArgumentException("Não é permitido alterar o cpf.");
        }
         
        cliente.setNome(clienteDTO.getNome()); 
        cliente.setEmail(clienteDTO.getEmail());
        cliente.setCpf(clienteDTO.getCpf());
        cliente.setTelefone(clienteDTO.getTelefone());
        cliente.setLogin(clienteDTO.getLogin());
        cliente.setSenha(passwordEncoder.encode(clienteDTO.getSenha()));
		cliente.setNivelAcesso(clienteDTO.getNivelAcesso());
		cliente.setUrlImagem(clienteDTO.getUrlImagem());

        Cliente clienteAtualizado = clienteRepository.save(cliente); 
        return new ClienteDTO(clienteAtualizado); 
    } 

     // Remover por ID 
    public void delete(Long id) { 
        if (!clienteRepository.existsById(id)) { 
            throw new EntityNotFoundException("Cliente não encontrado com ID: " + id); 
        } 
        clienteRepository.deleteById(id); 
    } 

     // Verifica cpf   
    public boolean existsByCpf(String cpf) {
        return clienteRepository.existsByCpf(cpf);
    }

}
