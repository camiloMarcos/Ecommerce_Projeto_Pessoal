package com.nutrii_formulas.models.usuario;

import com.nutrii_formulas.models.Carrinho;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.nutrii_formulas.models.Pedido;

@Entity
public class Cliente {

    // Identificação e Organização
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nomeCompleto;
    private String cpf;

    // Login / Acesso
    private String email;
    private String senha;
    private String foneWhatsapp;
    private boolean ativo;
    private LocalDate dataCadastro;

    // Endereço (entrega e cobrança)
    private String pais;
    private String estado;
    private String cidade;
    private String bairro;
    private String cep;
    private String rua;
    private String numero;
    private String complemento;

    // Relacionamento com o carrinho de compras (1 cliente tem 1 carrinho)
    @OneToOne(mappedBy = "cliente")
    private Carrinho carrinho;

    // RELACIONAMENTO COM PEDIDOS (1 cliente -> vários pedidos)
    @OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pedido> pedidosList = new ArrayList<>();


    // CONSTRUTORES
    public Cliente() {}

    public Cliente(String nomeCompleto, String cpf, String email, String senha, String foneWhatsapp, boolean ativo,
            LocalDate dataCadastro, String pais, String estado, String cidade, String bairro, String cep, String rua,
            String numero, String complemento, Carrinho carrinho) {
        this.nomeCompleto = nomeCompleto;
        this.cpf = cpf;
        this.email = email;
        this.senha = senha;
        this.foneWhatsapp = foneWhatsapp;
        this.ativo = ativo;
        this.dataCadastro = dataCadastro;
        this.pais = pais;
        this.estado = estado;
        this.cidade = cidade;
        this.bairro = bairro;
        this.cep = cep;
        this.rua = rua;
        this.numero = numero;
        this.complemento = complemento;
        this.carrinho = carrinho;
    }


    // GETTERS E SETTERS

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomeCompleto() { return nomeCompleto; }
    public void setNomeCompleto(String nomeCompleto) { this.nomeCompleto = nomeCompleto; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public String getFoneWhatsapp() { return foneWhatsapp; }
    public void setFoneWhatsapp(String foneWhatsapp) { this.foneWhatsapp = foneWhatsapp; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }

    public LocalDate getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDate dataCadastro) { this.dataCadastro = dataCadastro; }

    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public String getRua() { return rua; }
    public void setRua(String rua) { this.rua = rua; }

    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getComplemento() { return complemento; }
    public void setComplemento(String complemento) { this.complemento = complemento; }

    public Carrinho getCarrinho() { return carrinho; }
    public void setCarrinho(Carrinho carrinho) { this.carrinho = carrinho; }

    public List<Pedido> getPedidosList() { return pedidosList; }
    public void setPedidosList(List<Pedido> pedidosList) { this.pedidosList = pedidosList; }
}
