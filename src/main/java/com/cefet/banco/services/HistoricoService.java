package com.cefet.banco.services;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cefet.banco.dto.HistoricoDTO;
import com.cefet.banco.entities.Historico;
import com.cefet.banco.repositories.HistoricoRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class HistoricoService {
    @Autowired
    private HistoricoRepository historicoRepository;

    // Buscar todos 
    public List<HistoricoDTO> findAll(){ 
        List<Historico> listaHistorico = historicoRepository.findAll(); 
        return listaHistorico.stream().map(HistoricoDTO::new).toList(); 
    } 

    // Buscar por ID 
    public HistoricoDTO findById(Long id) { 
        Historico historico = historicoRepository.findById(id) 
                .orElseThrow(() -> new EntityNotFoundException("Histórico não encontrado com ID: " + id)); 
        return new HistoricoDTO(historico); 
    } 

    // Inserir Histórico
    public HistoricoDTO insert(HistoricoDTO historicoDTO){
        Historico historico = new Historico();
        historico.setConta(historicoDTO.getConta());
        historico.setDataAcesso(historicoDTO.getDataAcesso());
        historico.setIpAcesso(historicoDTO.getIpAcesso());
        Historico historicoSalvo = historicoRepository.save(historico);
        return new HistoricoDTO(historicoSalvo);
    }

    // Atualizar Histórico 
     public HistoricoDTO update(Long id, HistoricoDTO historicoDTO){
        Historico historico = historicoRepository.findById(id)
              .orElseThrow(() -> new EntityNotFoundException ("Histórico não encontrada com ID: " + id));
        historico.setConta(historicoDTO.getConta());
        historico.setDataAcesso(historicoDTO.getDataAcesso());
        historico.setIpAcesso(historicoDTO.getIpAcesso());
        Historico historicoAtualizado = historicoRepository.save(historico);
        return new HistoricoDTO(historicoAtualizado);

     }

     // Remover por ID 
    public void delete(Long id) { 
        if (!historicoRepository.existsById(id)) { 
            throw new EntityNotFoundException("Histórico não encontrada com ID: " + id); 
        } 
        historicoRepository.deleteById(id); 
    } 

    // Buscar Históricos por Conta 
    public List<HistoricoDTO> buscarPorConta(Long contaId){
        List<Historico> historicos = historicoRepository.findByContaId(contaId);
        return historicos.stream().map(HistoricoDTO::new).toList();
    }

}
