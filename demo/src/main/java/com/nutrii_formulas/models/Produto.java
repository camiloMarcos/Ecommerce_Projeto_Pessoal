package com.nutrii_formulas.models;

import java.time.LocalDate;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;

@Entity
public class Produto {

    // Identificação e Organização
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String descricao;
    private String codigoBarras;
    private boolean disponivel;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    @JsonBackReference
    private Categoria categoria;

    // Informações Comerciais
    private double precoCompra;
    private double precoVenda;
    private int qtdEstoque;
    private double peso; // ou volume
    private String marca;
    private LocalDate dataValidade;

    // Nutricional
    // private String informacaoNutricional;
    // private List<String> ingredientes;
    // private List<String> restricoes;
    // private PublicoAlvo publicoAlvo;

    // Regulatório
    // private String registroAnvisa;
    private String alergicos;

    // Marketing
    // private String imagemUrl;
    // private List<String> tags;

    // Enum para público alvo
    // public enum PublicoAlvo {
    // BEBES, IDOSOS, ACAMADOS, ADULTOS
    // }

    // Contrutores
    public Produto() {
    }

    public Produto(String nome, String descricao, String codigoBarras, boolean disponivel,
            Categoria categoria, double precoCompra, double precoVenda, int qtdEstoque, double peso, String marca,
            LocalDate dataValidade, String alergicos) {
        this.nome = nome;
        this.descricao = descricao;
        this.codigoBarras = codigoBarras;
        this.disponivel = disponivel;
        this.categoria = categoria;
        this.precoCompra = precoCompra;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
        this.peso = peso;
        this.marca = marca;
        this.dataValidade = dataValidade;
        this.alergicos = alergicos;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getCodigoBarras() {
        return codigoBarras;
    }

    public void setCodigoBarras(String codigoBarras) {
        this.codigoBarras = codigoBarras;
    }

    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public double getPrecoCompra() {
        return precoCompra;
    }

    public void setPrecoCompra(double precoCompra) {
        this.precoCompra = precoCompra;
    }

    public double getPrecoVenda() {
        return precoVenda;
    }

    public void setPrecoVenda(double precoVenda) {
        this.precoVenda = precoVenda;
    }

    public int getQtdEstoque() {
        return qtdEstoque;
    }

    public void setQtdEstoque(int qtdEstoque) {
        this.qtdEstoque = qtdEstoque;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    public String getAlergicos() {
        return alergicos;
    }

    public void setAlergicos(String alergicos) {
        this.alergicos = alergicos;
    }

}