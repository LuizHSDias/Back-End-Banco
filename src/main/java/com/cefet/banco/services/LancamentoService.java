package com.cefet.banco.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cefet.banco.dto.LancamentoDTO;
import com.cefet.banco.entities.Lancamento;
import com.cefet.banco.repositories.LancamentoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class LancamentoService {

    @Autowired
    private LancamentoRepository lancamentoRepository;

    // Buscar todos 
    public List<LancamentoDTO> findAll(){ 
        List<Lancamento> listaLancamento = lancamentoRepository.findAll(); 
        return listaLancamento.stream().map(LancamentoDTO::new).toList(); 
    } 

    // Buscar por ID 
    public LancamentoDTO findById(Long id) { 
        Lancamento lancamento = lancamentoRepository.findById(id) 
                .orElseThrow(() -> new EntityNotFoundException("Lançamento não encontrado com ID: " + id)); 
        return new LancamentoDTO(lancamento); 
    } 


    // Inserir Lançamento 
    public LancamentoDTO insert(LancamentoDTO lancamentoDTO){
        Lancamento lancamento = new Lancamento();
        lancamento.setValor(lancamentoDTO.getValor());
        lancamento.setTipo(lancamentoDTO.getTipoLancamento());
        lancamento.setOperacao(lancamentoDTO.getOperacaoLancamento());
        lancamento.setConta(lancamentoDTO.getConta());
        Lancamento lancamentoSalvo = lancamentoRepository.save(lancamento);
        return new LancamentoDTO(lancamentoSalvo);
    }

     // Atualizar Lançamento 
     public LancamentoDTO update(Long id, LancamentoDTO lancamentoDTO){
        Lancamento lancamento = lancamentoRepository.findById(id)
              .orElseThrow(() -> new EntityNotFoundException ("Conta não encontrada com ID: " + id));
        
         lancamento.setValor(lancamentoDTO.getValor());
        lancamento.setTipo(lancamentoDTO.getTipoLancamento());
        lancamento.setOperacao(lancamentoDTO.getOperacaoLancamento());
        lancamento.setConta(lancamentoDTO.getConta());

        Lancamento lancamentoAtualizado = lancamentoRepository.save(lancamento);
        return new LancamentoDTO(lancamentoAtualizado);
     }

    // Remover por ID 
    public void delete(Long id) { 
        if (!lancamentoRepository.existsById(id)) { 
            throw new EntityNotFoundException("Lançamento não encontrada com ID: " + id); 
        } 
        lancamentoRepository.deleteById(id); 
    } 

    // Buscar lançamentos por Conta
    public List<LancamentoDTO> buscarPorConta(Long contaId){
        List<Lancamento> lancamentos = lancamentoRepository.findByContaId(contaId);
        return lancamentos.stream().map(LancamentoDTO::new).toList();
    }
}