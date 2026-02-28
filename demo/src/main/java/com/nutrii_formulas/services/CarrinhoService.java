package com.nutrii_formulas.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutrii_formulas.models.Carrinho;
import com.nutrii_formulas.repositories.CarrinhoRepository;

@Service
public class CarrinhoService {

    @Autowired
    private CarrinhoRepository carrinhoRepository;

    /*
     * Busca todos os carrinhos cadastrados, return Lista de carrinhos e
     * RuntimeException se nenhum carrinho for encontrado
     */
    public List<Carrinho> findAll() {
        List<Carrinho> carrinhos = carrinhoRepository.findAll();

        if (carrinhos == null || carrinhos.isEmpty()) {
            throw new RuntimeException("Nenhum carrinho encontrado no banco de dados");
        }

        return carrinhos;
    }

    /*
     * Busca um carrinho por ID, return Carrinho encontrado,
     * IllegalArgumentException se o ID for inválido ou RuntimeException se o
     * carrinho não for encontrado
     */
    public Carrinho findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do carrinho inválido: deve ser um número positivo");
        }
        return carrinhoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado com o ID: " + id));
    }

    // Salva um carrinho
    public Carrinho save(Carrinho carrinho) {
        if (carrinho == null) {
            throw new IllegalArgumentException("Carrinho não pode ser nulo");
        }

        return carrinhoRepository.save(carrinho);
    }

    /**
     * Atualiza um carrinho existente - ID do carrinho a ser atualizado
     * return Carrinho atualizado, IllegalArgumentException se os dados forem
     * inválidos ou RuntimeException se o carrinho não for encontrado
     */
    public Carrinho update(Long id, Carrinho carrinhoAtualizado) {
        if (carrinhoAtualizado == null) {
            throw new IllegalArgumentException("Dados do carrinho não podem ser nulos");
        }

        // findById já valida o ID e verifica se existe
        Carrinho carrinhoExistente = findById(id);

        // Atualiza os campos do carrinho existente
        if (carrinhoAtualizado.getCliente() != null) {
            carrinhoExistente.setCliente(carrinhoAtualizado.getCliente());
        }

        if (carrinhoAtualizado.getDataAtualizacao() != null) {
            carrinhoExistente.setDataAtualizacao(carrinhoAtualizado.getDataAtualizacao());
        }

        if (carrinhoAtualizado.getItens() != null) {
            carrinhoExistente.setItens(carrinhoAtualizado.getItens());
        }

        return carrinhoRepository.save(carrinhoExistente);
    }

    /*
     * Deleta pelo ID, ID do carrinho a ser deletado, IllegalArgumentException se o
     * ID inválido ou RuntimeException se carrinho ñ encontrado.
     */
    public void deleteById(Long id) {
        findById(id);
        carrinhoRepository.deleteById(id);
    }

    /**
     * Busca o carrinho de um cliente específico
     * @param clienteId - ID do cliente
     * @return Carrinho do cliente
     * @throws RuntimeException se o carrinho não for encontrado
     */
    public Carrinho findByClienteId(Long clienteId) {
        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido: deve ser um número positivo");
        }
        return carrinhoRepository.findByClienteId(clienteId)
                .orElseThrow(() -> new RuntimeException("Carrinho não encontrado para o cliente com ID: " + clienteId));
    }
}
