package com.nutrii_formulas.services;

import com.nutrii_formulas.models.ItemCarrinho;
import com.nutrii_formulas.repositories.ItemDoCarrinhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemDoCarrinhoService {

    @Autowired
    private ItemDoCarrinhoRepository itemRepository;

    public List<ItemCarrinho> findAll() {
        List<ItemCarrinho> itens = itemRepository.findAll();

        if (itens == null || itens.isEmpty()) {
            throw new RuntimeException("Nenhum item de carrinho encontrado no banco de dados");
        }

        return itens;
    }

    // Busca um item de carrinho por ID
    public ItemCarrinho findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do item inválido: deve ser um número positivo");
        }

        Optional<ItemCarrinho> item = itemRepository.findById(id);

        if (item.isEmpty()) {
            throw new RuntimeException("Item não encontrado com o ID: " + id);
        }

        return item.get();
    }

    // Salva um item de carrinho
    public ItemCarrinho save(ItemCarrinho item) {
        if (item == null) {
            throw new IllegalArgumentException("Item não pode ser nulo");
        }

        if (item.getCarrinho() == null) {
            throw new IllegalArgumentException("Carrinho do item é obrigatório");
        }

        if (item.getProduto() == null) {
            throw new IllegalArgumentException("Produto do item é obrigatório");
        }

        if (item.getQuantidade() <= 0) {
            throw new IllegalArgumentException("Quantidade do item deve ser maior que zero");
        }

        if (item.getPrecoUnitario() < 0) {
            throw new IllegalArgumentException("Preço unitário não pode ser negativo");
        }

        return itemRepository.save(item);
    }

    public ItemCarrinho update(Long id, ItemCarrinho itemAtualizado) {
        if (itemAtualizado == null) {
            throw new IllegalArgumentException("Dados do item não podem ser nulos");
        }

        ItemCarrinho item = findById(id);

        if (itemAtualizado.getCarrinho() != null) {
            item.setCarrinho(itemAtualizado.getCarrinho());
        }

        if (itemAtualizado.getProduto() != null) {
            item.setProduto(itemAtualizado.getProduto());
        }

        if (itemAtualizado.getQuantidade() > 0) {
            item.setQuantidade(itemAtualizado.getQuantidade());
        } else if (itemAtualizado.getQuantidade() != 0) {
            throw new IllegalArgumentException("Quantidade do item deve ser maior que zero");
        }

        if (itemAtualizado.getPrecoUnitario() >= 0) {
            item.setPrecoUnitario(itemAtualizado.getPrecoUnitario());
        } else {
            throw new IllegalArgumentException("Preço unitário não pode ser negativo");
        }

        return itemRepository.save(item);
    }

    // Deleta pelo ID
    public void deleteById(Long id) {
        findById(id);
        itemRepository.deleteById(id);
    }

    // Calcula o subtotal de um item específico
    public double calcularSubtotal(Long id) {
        // buscarPorId já valida o ID e verifica se existe
        ItemCarrinho item = findById(id);
        return item.getSubtotal();
    }

    // Listar itens de um carrinho específico TRABALHAR ESSE METODO
    // public List<Item> listarPorCarrinho(Long carrinhoId) {
    // return itemRepository.findByCarrinhoId(carrinhoId); }
}
