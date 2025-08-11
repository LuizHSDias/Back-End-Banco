package com.cefet.banco.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cefet.banco.dto.ContaDTO;
import com.cefet.banco.entities.Cliente;
import com.cefet.banco.entities.Conta;
import com.cefet.banco.exceptions.OperacaoNaoPermitidaException;
import com.cefet.banco.repositories.ClienteRepository;
import com.cefet.banco.repositories.ContaRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ContaService {

    @Autowired
    private ContaRepository contaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    // --------------------
    // Métodos CRUD
    // --------------------
    public List<ContaDTO> findAll() {
        return contaRepository.findAll()
                .stream()
                .map(ContaDTO::new)
                .toList();
    }

    public ContaDTO findById(Long id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada com ID: " + id));
        return new ContaDTO(conta);
    }

    public ContaDTO insert(ContaDTO contaDTO) {
        Cliente cliente = clienteRepository.findById(contaDTO.getCliente().getId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        String numeroConta = gerarNumeroConta(cliente.getNome());

        if (contaDTO.getChavePix() != null && !contaDTO.getChavePix().isBlank()) {
            if (contaRepository.existsByChavePix(contaDTO.getChavePix())) {
                throw new DataIntegrityViolationException("Chave PIX já cadastrada");
            }
        }

        Conta conta = new Conta();
        conta.setNumero(numeroConta);
        conta.setSaldo(BigDecimal.ZERO);
        conta.setLimiteCredito(BigDecimal.ZERO);
        conta.setChavePix(contaDTO.getChavePix());
        conta.setCliente(cliente);

        return new ContaDTO(contaRepository.save(conta));
    }

    public ContaDTO update(Long id, ContaDTO contaDTO) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada com ID: " + id));

        if (contaDTO.getLimiteCredito() != null &&
            contaDTO.getLimiteCredito().compareTo(conta.getLimiteCredito()) > 0) {
            conta.setLimiteCredito(contaDTO.getLimiteCredito());
        }

        if (contaDTO.getChavePix() != null && !contaDTO.getChavePix().isBlank()) {
            if (contaRepository.existsByChavePix(contaDTO.getChavePix()) &&
                !contaDTO.getChavePix().equals(conta.getChavePix())) {
                throw new DataIntegrityViolationException("Chave PIX já cadastrada");
            }
            conta.setChavePix(contaDTO.getChavePix());
        }

        if (contaDTO.getCliente() != null) {
            Cliente cliente = clienteRepository.findById(contaDTO.getCliente().getId())
                    .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
            conta.setCliente(cliente);
        }

        return new ContaDTO(contaRepository.save(conta));
    }

    public void delete(Long id) {
        if (!contaRepository.existsById(id)) {
            throw new EntityNotFoundException("Conta não encontrada com ID: " + id);
        }
        contaRepository.deleteById(id);
    }

    public List<ContaDTO> buscarPorCliente(Long clienteId) {
        return contaRepository.findByClienteId(clienteId)
                .stream()
                .map(ContaDTO::new)
                .toList();
    }

    // --------------------
    // Validação de titularidade
    // --------------------
    private void validarTitularidade(Conta conta, Long clienteId) {
        if (!conta.getCliente().getId().equals(clienteId)) {
            throw new OperacaoNaoPermitidaException("Conta não pertence ao cliente autenticado");
        }
    }

    // --------------------
    // Operações financeiras
    // --------------------
    public void sacar(Long contaId, Long clienteId, BigDecimal valor) {
        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada"));

        validarTitularidade(conta, clienteId);

        BigDecimal saldoDisponivel = conta.getSaldo().add(conta.getLimiteCredito());
        if (valor.compareTo(saldoDisponivel) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente para saque");
        }

        conta.setSaldo(conta.getSaldo().subtract(valor));
        contaRepository.save(conta);
    }

    public void depositar(Long contaId, Long clienteId, BigDecimal valor) {
        Conta conta = contaRepository.findById(contaId)
                .orElseThrow(() -> new EntityNotFoundException("Conta não encontrada"));

        validarTitularidade(conta, clienteId);

        conta.setSaldo(conta.getSaldo().add(valor));

        BigDecimal saldoTotalCliente = contaRepository.findByClienteId(conta.getCliente().getId())
                .stream()
                .map(Conta::getSaldo)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        if (valor.compareTo(saldoTotalCliente) > 0) {
            BigDecimal bonus = valor.multiply(BigDecimal.valueOf(0.10));
            conta.setSaldo(conta.getSaldo().add(bonus));
        }

        contaRepository.save(conta);
    }

    public void transferir(Long contaOrigemId, Long clienteId, String numeroContaDestino, BigDecimal valor) {
        Conta contaOrigem = contaRepository.findById(contaOrigemId)
                .orElseThrow(() -> new EntityNotFoundException("Conta de origem não encontrada"));

        validarTitularidade(contaOrigem, clienteId);

        Conta contaDestino = contaRepository.findByNumero(numeroContaDestino)
                .orElseThrow(() -> new EntityNotFoundException("Conta de destino não encontrada"));

        if (contaOrigem.getId().equals(contaDestino.getId())) {
            throw new IllegalArgumentException("Não é permitido transferir para a mesma conta");
        }

        BigDecimal saldoDisponivel = contaOrigem.getSaldo().add(contaOrigem.getLimiteCredito());
        BigDecimal valorComTaxa = valor;

        if (!contaOrigem.getCliente().getId().equals(contaDestino.getCliente().getId())) {
            BigDecimal taxa = valor.multiply(BigDecimal.valueOf(0.10));
            valorComTaxa = valor.add(taxa);
        }

        if (valorComTaxa.compareTo(saldoDisponivel) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente para transferência");
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo().subtract(valorComTaxa));
        contaDestino.setSaldo(contaDestino.getSaldo().add(valor));

        contaRepository.save(contaOrigem);
        contaRepository.save(contaDestino);
    }

    public void pix(Long contaOrigemId, Long clienteId, String chavePixDestino, BigDecimal valor) {
        Conta contaOrigem = contaRepository.findById(contaOrigemId)
                .orElseThrow(() -> new EntityNotFoundException("Conta de origem não encontrada"));

        validarTitularidade(contaOrigem, clienteId);

        Conta contaDestino = contaRepository.findByChavePix(chavePixDestino)
                .orElseThrow(() -> new EntityNotFoundException("Chave PIX não encontrada"));

        if (contaOrigem.getId().equals(contaDestino.getId())) {
            throw new IllegalArgumentException("Não é permitido enviar Pix para a própria conta");
        }

        BigDecimal saldoDisponivel = contaOrigem.getSaldo().add(contaOrigem.getLimiteCredito());
        if (valor.compareTo(saldoDisponivel) > 0) {
            throw new IllegalArgumentException("Saldo insuficiente para Pix");
        }

        contaOrigem.setSaldo(contaOrigem.getSaldo().subtract(valor));
        contaDestino.setSaldo(contaDestino.getSaldo().add(valor));

        contaRepository.save(contaOrigem);
        contaRepository.save(contaDestino);
    }

    // --------------------
    // Métodos auxiliares
    // --------------------
    private String gerarNumeroConta(String nomeCliente) {
        String iniciais = nomeCliente.substring(0, 2).toUpperCase();
        String sufixo = String.format("%06d", new Random().nextInt(1_000_000));
        String numeroConta = iniciais + "-" + sufixo;

        while (contaRepository.existsByNumero(numeroConta)) {
            sufixo = String.format("%06d", new Random().nextInt(1_000_000));
            numeroConta = iniciais + "-" + sufixo;
        }
        return numeroConta;
    }

    public boolean existsByNumero(String numero) {
        return contaRepository.existsByNumero(numero);
    }

    public boolean existsByChavePix(String chavePix) {
        return contaRepository.existsByChavePix(chavePix);
    }
}
