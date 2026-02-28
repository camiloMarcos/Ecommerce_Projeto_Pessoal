package com.nutrii_formulas.services;

import com.nutrii_formulas.models.Pagamento;
import com.nutrii_formulas.repositories.PagamentoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PagamentoService {

    @Autowired
    private PagamentoRepository pagamentoRepository;

    /**
     * Busca todos os pagamentos cadastrados
     * @return Lista de pagamentos
     * @throws RuntimeException se nenhum pagamento for encontrado
     */
    public List<Pagamento> findAll() {
        List<Pagamento> pagamentos = pagamentoRepository.findAll();
        
        if (pagamentos == null || pagamentos.isEmpty()) {
            throw new RuntimeException("Nenhum pagamento encontrado no banco de dados");
        }
        
        return pagamentos;
    }

    /**
     * Busca um pagamento específico pelo ID
     * @param id - ID do pagamento
     * @return Pagamento encontrado
     * @throws IllegalArgumentException se o ID for inválido
     * @throws RuntimeException se o pagamento não for encontrado
     */
    public Pagamento findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do pagamento inválido: deve ser um número positivo");
        }

        Optional<Pagamento> pagamento = pagamentoRepository.findById(id);
        
        if (pagamento.isEmpty()) {
            throw new RuntimeException("Pagamento não encontrado com o ID: " + id);
        }
        
        return pagamento.get();
    }

    /**
     * Salva um novo pagamento
     * @param pagamento - Pagamento a ser salvo
     * @return Pagamento salvo
     * @throws IllegalArgumentException se o pagamento for nulo ou dados inválidos
     */
    public Pagamento save(Pagamento pagamento) {
        if (pagamento == null) {
            throw new IllegalArgumentException("Pagamento não pode ser nulo");
        }
        
        if (pagamento.getPedido() == null) {
            throw new IllegalArgumentException("Pedido do pagamento é obrigatório");
        }
        
        if (pagamento.getTipo() == null) {
            throw new IllegalArgumentException("Tipo de pagamento é obrigatório");
        }

        if (pagamento.getValor() <= 0) {
            throw new IllegalArgumentException("Valor do pagamento deve ser positivo");
        }
        
        return pagamentoRepository.save(pagamento);
    }

    /**
     * Atualiza um pagamento existente
     * @param id - ID do pagamento a ser atualizado
     * @param pagamentoAtualizado - Dados atualizados do pagamento
     * @return Pagamento atualizado
     * @throws IllegalArgumentException se os dados forem inválidos
     * @throws RuntimeException se o pagamento não for encontrado
     */
    public Pagamento update(Long id, Pagamento pagamentoAtualizado) {
        if (pagamentoAtualizado == null) {
            throw new IllegalArgumentException("Dados do pagamento não podem ser nulos");
        }
        
        // findById já valida o ID e verifica se existe
        Pagamento pagamento = findById(id);
        
        if (pagamentoAtualizado.getPedido() != null) {
            pagamento.setPedido(pagamentoAtualizado.getPedido());
        }
        
        if (pagamentoAtualizado.getTipo() != null) {
            pagamento.setTipo(pagamentoAtualizado.getTipo());
        }
        
        if (pagamentoAtualizado.getStatus() != null) {
            pagamento.setStatus(pagamentoAtualizado.getStatus());
        }

        if (pagamentoAtualizado.getValor() > 0) {
            pagamento.setValor(pagamentoAtualizado.getValor());
        }
        
        if (pagamentoAtualizado.getDataPagamento() != null) {
            pagamento.setDataPagamento(pagamentoAtualizado.getDataPagamento());
        }
        
        return pagamentoRepository.save(pagamento);
    }

    /**
     * Deleta um pagamento pelo ID
     * @param id - ID do pagamento a ser deletado
     * @throws IllegalArgumentException se o ID for inválido
     * @throws RuntimeException se o pagamento não for encontrado
     */
    public void delete(Long id) {
        // findById já valida o ID e verifica se existe
        findById(id);
        pagamentoRepository.deleteById(id);
    }
}
