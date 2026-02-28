package com.nutrii_formulas.DTOs;

import java.time.LocalDate;

/**
 * DTO - DATA TRANSFER OBJECT (Objeto de Transferência de Dados)
 * 
 * O QUE É UM DTO?
 * ===============
 * Um DTO é uma classe que serve para TRANSFERIR DADOS entre camadas da aplicação.
 * Ele NÃO é uma entidade do banco de dados (não tem @Entity).
 * É usado para:
 * 
 * 1️⃣ SEGURANÇA - Não expõe dados sensíveis da entidade real
 *    Exemplo: O DTO pode não incluir 'precoCompra' (custo interno)
 * 
 * 2️⃣ FLEXIBILIDADE - Você pode enviar/receber dados sem relações complexas
 *    Exemplo: Em vez de enviar um objeto Categoria inteiro, envía só o ID
 * 
 * 3️⃣ PERFORMANCE - Evita carregar dados desnecessários do banco
 *    Exemplo: Não carrega relações complexas (@ManyToOne, @OneToMany)
 * 
 * 4️⃣ SEPARAÇÃO DE RESPONSABILIDADES
 *    - Entidade (Produto.java) = Representa os dados NO BANCO DE DADOS
 *    - DTO (ProdutoDTO.java) = Representa os dados QUE TRAFEGAM PELA API
 * 
 * EXEMPLO PRÁTICO:
 * ================
 * Quando o cliente faz uma requisição GET /produtos/1
 * A aplicação faz:
 *   1. Busca Produto do banco (entidade com todas as relações)
 *   2. Converte para ProdutoDTO (apenas dados necessários)
 *   3. Envia ProdutoDTO em JSON pro cliente
 * 
 * O cliente recebe JSON simples e não precisa das relações complexas do banco
 */
public class ProdutoDTO {

    // ============ IDENTIFICAÇÃO E ORGANIZAÇÃO ============
    
    // ID único do produto
    private Long id;

    // Nome do produto (ex: "Whey Protein Gold Standard")
    private String nome;

    // Descrição detalhada (ex: "Proteína em pó com 24g de proteína por dose")
    private String descricao;

    // Código de barras do produto (para identificação em prateleira/estoque)
    private String codigoBarras;

    // Se o produto está disponível para compra (true = sim, false = fora de estoque)
    private boolean disponivel;

    // ID da categoria (em vez de enviar o objeto Categoria inteiro)
    // Isso evita carregar dados desnecessários
    private Long categoriaId;

    // ============ INFORMAÇÕES COMERCIAIS ============

    // Preço que a loja pagou para comprar o produto
    // ⚠️ Geralmente NÃO é enviado pro cliente (informação sensível)
    // Mas aqui incluímos para operações internas
    private double precoCompra;

    // Preço que o cliente paga para comprar o produto
    // Este sim é enviado pro cliente sempre!
    private double precoVenda;

    // Quantidade em estoque (quantos itens tem disponível no armazém)
    private int qtdEstoque;

    // Peso do produto em kg (usado para cálculo de frete)
    private double peso;

    // Marca do produto (ex: "Optimum Nutrition", "Probiótica")
    private String marca;

    // Data de validade do produto
    private LocalDate dataValidade;

    // ============ INFORMAÇÕES REGULATÓRIAS ============

    // Informação sobre alérgicos (ex: "Contém glúten, leite")
    private String alergicos;


    // ============ CONSTRUTORES ============

    /**
     * Construtor vazio (necessário para Spring Framework deserializar JSON)
     */
    public ProdutoDTO() {
    }

    /**
     * Construtor com todos os parâmetros
     * Útil quando você quer criar um DTO manualmente
     */
    public ProdutoDTO(Long id, String nome, String descricao, String codigoBarras, 
                     boolean disponivel, Long categoriaId, double precoCompra, 
                     double precoVenda, int qtdEstoque, double peso, String marca, 
                     LocalDate dataValidade, String alergicos) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.codigoBarras = codigoBarras;
        this.disponivel = disponivel;
        this.categoriaId = categoriaId;
        this.precoCompra = precoCompra;
        this.precoVenda = precoVenda;
        this.qtdEstoque = qtdEstoque;
        this.peso = peso;
        this.marca = marca;
        this.dataValidade = dataValidade;
        this.alergicos = alergicos;
    }


    // ============ GETTERS E SETTERS ============
    // Métodos para acessar e modificar os atributos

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

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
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


    // ============ MÉTODO AUXILIAR ============

    /**
     * Sobrescrita do toString() para debug
     * Quando você imprime este objeto, mostra as informações de forma legível
     */
    @Override
    public String toString() {
        return "ProdutoDTO{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", preco=" + precoVenda +
                ", estoque=" + qtdEstoque +
                ", disponivel=" + disponivel +
                '}';
    }
}
