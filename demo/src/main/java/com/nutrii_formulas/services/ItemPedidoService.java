package com.nutrii_formulas.services;

import com.nutrii_formulas.models.ItemPedido;
import com.nutrii_formulas.repositories.ItemPedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemPedidoService {

    @Autowired
    private ItemPedidoRepository itemPedidoRepository;

    /*
     * Busca todos os itensDePedido cadastrados, return Lista de itens ou
     * RuntimeException se nenhum for encontrado
     */
    public List<ItemPedido> findAll() {
        List<ItemPedido> itens = itemPedidoRepository.findAll();

        if (itens == null || itens.isEmpty()) {
            throw new RuntimeException("Nenhum item de pedido encontrado no banco de dados");
        }
        return itens;
    }

    // Busca por ID
    public ItemPedido findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do item de pedido inválido: deve ser um número positivo");
        }
        ItemPedido item = itemPedidoRepository.findById(id).orElse(null);

        if (item == null) {
            throw new RuntimeException("Item de pedido não encontrado com o ID: " + id);
        }
        return item;
    }

    // Salva um item de pedido
    public ItemPedido save(ItemPedido itemPedido) {
        if (itemPedido == null) {
            throw new IllegalArgumentException("Item de pedido não pode ser nulo");
        }

        if (itemPedido.getPedido() == null) {
            throw new IllegalArgumentException("Pedido do item é obrigatório");
        }

        if (itemPedido.getProduto() == null) {
            throw new IllegalArgumentException("Produto do item é obrigatório");
        }

        if (itemPedido.getQuantidade() <= 0) {
            throw new IllegalArgumentException("Quantidade do item deve ser maior que zero");
        }

        if (itemPedido.getPrecoPago() < 0) {
            throw new IllegalArgumentException("Preço pago não pode ser negativo");
        }

        return itemPedidoRepository.save(itemPedido);
    }

    /*
     * Atualiza itemdepedido existente - ID do item a ser atualizado
     * return Item atualizado, IllegalArgumentException se os dados forem inválidos
     * ou RuntimeException se o item não for encontrado
     */
    public ItemPedido update(Long id, ItemPedido itemAtualizado) {
        if (itemAtualizado == null) {
            throw new IllegalArgumentException("Dados do item de pedido não podem ser nulos");
        }

        // buscarPorId já valida o ID e verifica se existe
        ItemPedido item = findById(id);

        if (itemAtualizado.getPedido() != null) {
            item.setPedido(itemAtualizado.getPedido());
        }

        if (itemAtualizado.getProduto() != null) {
            item.setProduto(itemAtualizado.getProduto());
        }

        if (itemAtualizado.getQuantidade() > 0) {
            item.setQuantidade(itemAtualizado.getQuantidade());
        } else if (itemAtualizado.getQuantidade() != 0) {
            throw new IllegalArgumentException("Quantidade do item deve ser maior que zero");
        }

        if (itemAtualizado.getPrecoPago() >= 0) {
            item.setPrecoPago(itemAtualizado.getPrecoPago());
        } else {
            throw new IllegalArgumentException("Preço pago não pode ser negativo");
        }

        return itemPedidoRepository.save(item);
    }

    // Deleta pelo ID
    public void deleteById(Long id) {
        // findById já valida o ID e verifica se existe
        findById(id);
        itemPedidoRepository.deleteById(id);
    }
}
