package com.cefet.banco.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.cefet.banco.dto.ContaDTO;
import com.cefet.banco.dto.HistoricoDTO;
import com.cefet.banco.dto.LancamentoDTO;
import com.cefet.banco.services.ContaService;
import com.cefet.banco.services.HistoricoService;
import com.cefet.banco.services.LancamentoService;

@RestController
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    @Autowired
    private LancamentoService lancamentoService;

    @Autowired 
    private HistoricoService historicoService;

     @GetMapping("/{id}") 
    public ResponseEntity<ContaDTO> findById(@PathVariable Long id) { 
        ContaDTO contaDTO = contaService.findById(id); 
        return ResponseEntity.ok(contaDTO); 
    } 

     @GetMapping 
    public ResponseEntity<List<ContaDTO>> findAll() { 
        List<ContaDTO> contas = contaService.findAll(); 
        return ResponseEntity.ok(contas); 
    } 

     @PostMapping 
    public ResponseEntity<ContaDTO> create(@RequestBody ContaDTO contaDTO) { 
        ContaDTO contaNovo = contaService.insert(contaDTO); 
        return ResponseEntity.status(201).body(contaNovo); 
    } 

     @PutMapping("/{id}") 
    public ResponseEntity<ContaDTO> update(@PathVariable Long id, @RequestBody ContaDTO contaDTO) { 
        ContaDTO contaAtualizado = contaService.update(id, contaDTO); 
        return ResponseEntity.ok(contaAtualizado); 
    }
    
    @DeleteMapping("/{id}") 
    public ResponseEntity<Void> delete(@PathVariable Long id) { 
        contaService.delete(id); 
        return ResponseEntity.noContent().build(); 
    }

     @GetMapping("/existe/numero")
     public ResponseEntity<Boolean> existsByNumero(@RequestParam String numero){
        Boolean resultado = contaService.existsByNumero(numero);
        return ResponseEntity.ok(resultado);
     }

     @GetMapping("/existe/pix")
     public ResponseEntity<Boolean> existsByChavePix(@RequestParam String chavePix){
        Boolean resultado = contaService.existsByChavePix(chavePix);
        return ResponseEntity.ok(resultado);
     }

     @GetMapping("/{id}/lancamentos")
     public ResponseEntity<List<LancamentoDTO>> listarLancamentosDaConta(@PathVariable Long id){
        List<LancamentoDTO> lancamentos = lancamentoService.buscarPorConta(id);
        return ResponseEntity.ok(lancamentos);
     }

     @GetMapping("/{id}/historicos")
     public ResponseEntity<List<HistoricoDTO>> listarHistoricosDaConta(@PathVariable Long id){
        List<HistoricoDTO> historicos = historicoService.buscarPorConta(id);
        return ResponseEntity.ok(historicos);
     }

}