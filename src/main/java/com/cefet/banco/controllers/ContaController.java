package com.cefet.banco.controllers;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import com.cefet.banco.dto.ContaDTO;
import com.cefet.banco.dto.HistoricoDTO;
import com.cefet.banco.dto.LancamentoDTO;
import com.cefet.banco.repositories.ClienteRepository;
import com.cefet.banco.services.ContaService;
import com.cefet.banco.services.HistoricoService;
import com.cefet.banco.services.LancamentoService;

import jakarta.persistence.EntityNotFoundException;

@RestController
@RequestMapping("/contas")
public class ContaController {

    @Autowired
    private ContaService contaService;

    @Autowired
    private LancamentoService lancamentoService;

    @Autowired
    private HistoricoService historicoService;

    @Autowired
    private ClienteRepository clienteRepository;

    // Método auxiliar para pegar o ID do cliente autenticado
    private Long getClienteIdAutenticado() {
        String cpfOuLogin = SecurityContextHolder.getContext().getAuthentication().getName();
        return clienteRepository.findByCpf(cpfOuLogin)
                .orElseThrow(() -> new EntityNotFoundException("Cliente autenticado não encontrado"))
                .getId();
    }

    // CRUD
    @GetMapping("/{id}")
    public ResponseEntity<ContaDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<ContaDTO>> findAll() {
        return ResponseEntity.ok(contaService.findAll());
    }

    @PostMapping
    public ResponseEntity<ContaDTO> create(@RequestBody ContaDTO contaDTO) {
        return ResponseEntity.status(201).body(contaService.insert(contaDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ContaDTO> update(@PathVariable Long id, @RequestBody ContaDTO contaDTO) {
        return ResponseEntity.ok(contaService.update(id, contaDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        contaService.delete(id);
        return ResponseEntity.noContent().build();
    }

    // Consultas auxiliares
    @GetMapping("/existe/numero")
    public ResponseEntity<Boolean> existsByNumero(@RequestParam String numero) {
        return ResponseEntity.ok(contaService.existsByNumero(numero));
    }

    @GetMapping("/existe/pix")
    public ResponseEntity<Boolean> existsByChavePix(@RequestParam String chavePix) {
        return ResponseEntity.ok(contaService.existsByChavePix(chavePix));
    }

    @GetMapping("/{id}/lancamentos")
    public ResponseEntity<List<LancamentoDTO>> listarLancamentosDaConta(@PathVariable Long id) {
        return ResponseEntity.ok(lancamentoService.buscarPorConta(id));
    }

    @GetMapping("/{id}/historicos")
    public ResponseEntity<List<HistoricoDTO>> listarHistoricosDaConta(@PathVariable Long id) {
        return ResponseEntity.ok(historicoService.buscarPorConta(id));
    }

    // Operações financeiras
    @PostMapping("/{id}/sacar")
    public ResponseEntity<Void> sacar(@PathVariable Long id, @RequestParam BigDecimal valor) {
        contaService.sacar(id, getClienteIdAutenticado(), valor);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/depositar")
    public ResponseEntity<Void> depositar(@PathVariable Long id, @RequestParam BigDecimal valor) {
        contaService.depositar(id, getClienteIdAutenticado(), valor);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/transferir")
    public ResponseEntity<Void> transferir(@PathVariable Long id, @RequestParam String numeroDestino, @RequestParam BigDecimal valor) {
        contaService.transferir(id, getClienteIdAutenticado(), numeroDestino, valor);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/pix")
    public ResponseEntity<Void> pix(@PathVariable Long id, @RequestParam String chavePixDestino, @RequestParam BigDecimal valor) {
        contaService.pix(id, getClienteIdAutenticado(), chavePixDestino, valor);
        return ResponseEntity.noContent().build();
    }
}
