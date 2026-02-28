package com.nutrii_formulas.models;

import com.nutrii_formulas.models.usuario.Cliente;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*  É criado quando o cliente finaliza a compra, ou seja, após o pagamento.
    O pedido é diferente do carrinho, pois o carrinho é um local onde o cliente adiciona os produtos que deseja comprar, mas o pedido é criado somente quando a compra é finalizada. */

@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // RELAÇÃO PEDIDO X CLIENTE. (1 cliente, → vários pedidos)
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    private LocalDate dataPedido;

    private String status; // Ex: "Pendente", "Pago", "Enviado", "Entregue", etc.

    private double valorTotal;

    private String enderecoEntrega;

    // RELACIONAMENTO COM ITENS DO PEDIDO (1 Pedido -> vários ItemPedido)
    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ItemPedido> itens = new ArrayList<>();

    // CONSTRUTORES
    public Pedido() {
    }

    public Pedido(Cliente cliente, LocalDate dataPedido, String status, double valorTotal, String enderecoEntrega) {
        this.cliente = cliente;
        this.dataPedido = dataPedido;
        this.status = status;
        this.valorTotal = valorTotal;
        this.enderecoEntrega = enderecoEntrega;
        this.itens = new ArrayList<>();
    }

    // GETTERES e SETTERS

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

    public LocalDate getDataPedido() {
        return dataPedido;
    }

    public void setDataPedido(LocalDate dataPedido) {
        this.dataPedido = dataPedido;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getEnderecoEntrega() {
        return enderecoEntrega;
    }

    public void setEnderecoEntrega(String enderecoEntrega) {
        this.enderecoEntrega = enderecoEntrega;
    }

    public List<ItemPedido> getItens() {
        return itens;
    }

    public void setItens(List<ItemPedido> itens) {
        this.itens = itens;
    }

}