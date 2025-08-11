package com.cefet.banco.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cefet.banco.dto.ContaDTO;
import com.cefet.banco.entities.Conta;
import com.cefet.banco.repositories.ContaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    // Buscar todas as contas
    public List<ContaDTO> findAll() {
    List<Conta> listaContas = contaRepository.findAll();
	return listaContas.stream().map(ContaDTO::new).toList();
    }

    // Buscar conta por ID
    public ContaDTO findById(Long id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada com ID: " + id));
        return new ContaDTO(conta);
    }

    // Inserir nova conta (RF-04)
    public ContaDTO insert(ContaDTO contaDTO) {

        Conta conta = new Conta();
        conta.setNumero(contaDTO.getNumero());
        conta.setSaldo(contaDTO.getSaldo());
        conta.setLimiteCredito(contaDTO.getLimiteCredito());
        conta.setChavePix(contaDTO.getChavePix());
        conta.setCliente(contaDTO.getCliente());

        Conta contaSalva = contaRepository.save(conta);
        return new ContaDTO(contaSalva);
    }

    // Atualizar conta (limite e Pix)
    public ContaDTO update(Long id, ContaDTO contaDTO) {

        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada com ID: " + id));

        conta.setNumero(contaDTO.getNumero());
        conta.setSaldo(contaDTO.getSaldo());
        conta.setLimiteCredito(contaDTO.getLimiteCredito());
        conta.setChavePix(contaDTO.getChavePix());
        conta.setCliente(contaDTO.getCliente());

        Conta contaAtualizada = contaRepository.save(conta);
        return new ContaDTO(contaAtualizada);
    }

    // Remover conta
    public void delete(Long id) {
        if (!contaRepository.existsById(id)) {
            throw new EntityNotFoundException("Conta não encontrada com ID: " + id);
        }
        contaRepository.deleteById(id);
    }

    // Buscar contas de um cliente
    public List<ContaDTO> buscarPorCliente(Long clienteId) {
        return contaRepository.findByClienteId(clienteId).stream().map(ContaDTO::new).toList();
    }

     public boolean existsByNumero(String numero) {
        return contaRepository.existsByNumero(numero);
    }

    public boolean existsByChavePix(String chavePix) {
        return contaRepository.existsByChavePix(chavePix);
    }

}