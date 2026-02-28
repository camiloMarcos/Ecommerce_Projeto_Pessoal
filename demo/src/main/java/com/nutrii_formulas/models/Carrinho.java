package com.nutrii_formulas.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.nutrii_formulas.models.usuario.Cliente;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;

// O carrinho de compras é um local onde o cliente pode adicionar os produtos que deseja comprar, mas o pedido é criado somente quando a compra é finalizada.

@Entity
public class Carrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RELACIONAMENTO COM O CLIENTE
    @OneToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    // 1 CARRINHO -> VÁRIOS ITENS. ????? como seria para editar os do carrinho??????
    @OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemCarrinho> itens = new ArrayList<>();

    // DATA DE CRIAÇÃO OU ATUALIZAÇÃOo
    private LocalDateTime dataAtualizacao;

    // CONSTRUTORES
    public Carrinho() {
    }

    public Carrinho(Cliente cliente, List<ItemCarrinho> itens, LocalDateTime dataAtualizacao) {
        this.cliente = cliente;
        this.itens = itens;
        this.dataAtualizacao = dataAtualizacao;
    }

    // GETTERS E SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public List<ItemCarrinho> getItens() {
        return itens;
    }

    public void setItens(List<ItemCarrinho> itens) {
        this.itens = itens;
    }

    public LocalDateTime getDataAtualizacao() {
        return dataAtualizacao;
    }

    public void setDataAtualizacao(LocalDateTime dataAtualizacao) {
        this.dataAtualizacao = dataAtualizacao;
    }

    // ============ MÉTODOS ESPECÍFICOS DO CARRINHO ============

    /**
     * ADICIONAR ITEM AO CARRINHO
     * Se o produto já existe, aumenta a quantidade
     * Se é um produto novo, adiciona como novo item
     * 
     * @param produto    - O produto a ser adicionado
     * @param quantidade - Quantidade desejada
     */
    public void adicionarItem(Produto produto, int quantidade) {
        // Se a quantidade é inválida, não faz nada
        if (quantidade <= 0) {
            return;
        }

        // Procura se o produto já existe no carrinho
        ItemCarrinho itemExistente = itens.stream()
                .filter(item -> item.getProduto().getId().equals(produto.getId()))
                .findFirst()
                .orElse(null);

        // Se o produto JÁ EXISTE no carrinho, apenas aumenta a quantidade
        if (itemExistente != null) {
            itemExistente.setQuantidade(itemExistente.getQuantidade() + quantidade);
        }
        // Se é um PRODUTO NOVO, cria um novo item no carrinho
        else {
            ItemCarrinho novoItem = new ItemCarrinho();
            novoItem.setCarrinho(this);
            novoItem.setProduto(produto);
            novoItem.setQuantidade(quantidade);
            // Pega o preço atual do produto
            novoItem.setPrecoUnitario(produto.getPrecoVenda());
            itens.add(novoItem);
        }

        // Atualiza a data quando algo muda no carrinho
        this.dataAtualizacao = LocalDateTime.now();
    }

    /**
     * AUMENTAR QUANTIDADE DE UM ITEM
     * Incrementa a quantidade de um item que já existe no carrinho
     * 
     * @param idProduto  - ID do produto
     * @param quantidade - Quantos itens adicionar
     * @return true se conseguiu aumentar, false se não encontrou o item
     */
    public boolean aumentarQuantidade(Long idProduto, int quantidade) {
        // Se a quantidade é inválida, não faz nada
        if (quantidade <= 0) {
            return false;
        }

        // Procura o item com esse ID de produto
        ItemCarrinho item = itens.stream()
                .filter(i -> i.getProduto().getId().equals(idProduto))
                .findFirst()
                .orElse(null);

        // Se encontrou, aumenta a quantidade
        if (item != null) {
            item.setQuantidade(item.getQuantidade() + quantidade);
            this.dataAtualizacao = LocalDateTime.now();
            return true;
        }

        // Se não encontrou, retorna false
        return false;
    }

    /**
     * DIMINUIR QUANTIDADE DE UM ITEM
     * Reduz a quantidade de um item
     * Se a quantidade chegar a 0 ou menos, remove o item do carrinho
     * 
     * @param idProduto  - ID do produto
     * @param quantidade - Quantos itens remover
     * @return true se conseguiu diminuir, false se não encontrou o item
     */
    public boolean diminuirQuantidade(Long idProduto, int quantidade) {
        // Se a quantidade é inválida, não faz nada
        if (quantidade <= 0) {
            return false;
        }

        // Procura o item com esse ID de produto
        ItemCarrinho item = itens.stream()
                .filter(i -> i.getProduto().getId().equals(idProduto))
                .findFirst()
                .orElse(null);

        // Se encontrou o item
        if (item != null) {
            int novaQuantidade = item.getQuantidade() - quantidade;

            // Se a quantidade ficar menor ou igual a zero, remove o item
            if (novaQuantidade <= 0) {
                itens.remove(item);
            }
            // Se ficar positiva, apenas atualiza
            else {
                item.setQuantidade(novaQuantidade);
            }

            this.dataAtualizacao = LocalDateTime.now();
            return true;
        }

        // Se não encontrou, retorna false
        return false;
    }

    /**
     * REMOVER ITEM DO CARRINHO
     * Remove completamente um produto do carrinho, independente da quantidade
     * 
     * @param idProduto - ID do produto a remover
     * @return true se conseguiu remover, false se não encontrou o item
     */
    public boolean removerItem(Long idProduto) {
        // Procura e remove o item com esse ID de produto
        boolean removeu = itens.removeIf(item -> item.getProduto().getId().equals(idProduto));

        // Se removeu algo, atualiza a data
        if (removeu) {
            this.dataAtualizacao = LocalDateTime.now();
        }

        return removeu;
    }

    /**
     * LIMPAR CARRINHO
     * Remove todos os itens do carrinho de uma vez
     * (Útil quando o cliente desiste da compra ou finaliza o pedido)
     */
    public void limparCarrinho() {
        itens.clear();
        this.dataAtualizacao = LocalDateTime.now();
    }

    /**
     * VERIFICAR SE PRODUTO EXISTE NO CARRINHO
     * Útil para saber se um produto já foi adicionado
     * 
     * @param idProduto - ID do produto
     * @return true se o produto já está no carrinho, false caso contrário
     */
    public boolean contemProduto(Long idProduto) {
        return itens.stream()
                .anyMatch(item -> item.getProduto().getId().equals(idProduto));
    }

    /**
     * OBTER QUANTIDADE DE ITENS DIFERENTES
     * (Não é a quantidade total de produtos, mas quantos tipos diferentes tem)
     * 
     * @return quantidade de tipos diferentes de itens
     */
    public int obterQuantidadeItens() {
        return itens.size();
    }

    /**
     * CALCULAR TOTAL DO CARRINHO
     * Soma o valor de todos os itens (quantidade × preço unitário)
     * 
     * @return valor total do carrinho
     */
    public double calcularTotal() {
        return itens.stream()
                .mapToDouble(item -> item.getPrecoUnitario() * item.getQuantidade())
                .sum();
    }

    /**
     * OBTER ITEM ESPECÍFICO DO CARRINHO
     * Encontra um item usando o ID do produto
     * 
     * @param idProduto - ID do produto
     * @return ItemCarrinho se encontrar, ou null se não encontrar
     */
    public ItemCarrinho obterItem(Long idProduto) {
        return itens.stream()
                .filter(item -> item.getProduto().getId().equals(idProduto))
                .findFirst()
                .orElse(null);
    }
}
