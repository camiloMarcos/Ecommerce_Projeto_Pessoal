package com.nutrii_formulas.models;

import jakarta.persistence.*;


@Entity
public class ItemCarrinho {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RELACIONAMENTO COM O CARRINHO, (1 Carrinho -> vários Itens)
    @ManyToOne
    @JoinColumn(name = "carrinho_id")
    private Carrinho carrinho;

    // RELACIONAMENTO COM O PRODUTO, (vários Itens -> 1 Produto)
    @ManyToOne
    @JoinColumn(name = "produto_id")
    private Produto produto;

    private int quantidade;

    private double precoUnitario; // ??????? de onde vem esse preço unitário = preço do produto????

    // CONSTRUTORES
    public ItemCarrinho() {}
    public ItemCarrinho(Carrinho carrinho, Produto produto, int quantidade, double precoUnitario) {
        this.carrinho = carrinho;
        this.produto = produto;
        this.quantidade = quantidade;
        this.precoUnitario = precoUnitario;
    }

    // GETTERS E SETTERS
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Carrinho getCarrinho() { return carrinho; }
    public void setCarrinho(Carrinho carrinho) { this.carrinho = carrinho; }

    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }

    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }



    public double getSubtotal() {
        return precoUnitario * quantidade; }

}





