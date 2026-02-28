package com.nutrii_formulas.services;

import com.nutrii_formulas.models.Carrinho;
import com.nutrii_formulas.models.ItemCarrinho;
import com.nutrii_formulas.models.ItemPedido;
import com.nutrii_formulas.models.Pedido;
import com.nutrii_formulas.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    /**
     * Busca todos os pedidos cadastrados
     * 
     * @return Lista de pedidos
     * @throws RuntimeException se nenhum pedido for encontrado
     */
    public List<Pedido> findAll() {
        List<Pedido> pedidos = pedidoRepository.findAll();

        if (pedidos == null || pedidos.isEmpty()) {
            throw new RuntimeException("Nenhum pedido encontrado no banco de dados");
        }

        return pedidos;
    }

    /**
     * Busca um pedido específico pelo ID
     * 
     * @param id - ID do pedido
     * @return Pedido encontrado
     * @throws IllegalArgumentException se o ID for inválido
     * @throws RuntimeException         se o pedido não for encontrado
     */
    public Pedido findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do pedido inválido: deve ser um número positivo");
        }

        Optional<Pedido> pedido = pedidoRepository.findById(id);

        if (pedido.isEmpty()) {
            throw new RuntimeException("Pedido não encontrado com o ID: " + id);
        }

        return pedido.get();
    }

    /**
     * Busca pedidos de um cliente específico
     * 
     * @param clienteId - ID do cliente
     * @return Lista de pedidos do cliente
     * @throws IllegalArgumentException se o ID do cliente for inválido
     */
    public List<Pedido> findByClienteId(Long clienteId) {
        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido: deve ser um número positivo");
        }

        return pedidoRepository.findByClienteId(clienteId);
    }

    /**
     * Salva um novo pedido
     * 
     * @param pedido - Pedido a ser salvo
     * @return Pedido salvo
     * @throws IllegalArgumentException se o pedido for nulo ou dados inválidos
     */
    public Pedido save(Pedido pedido) {
        if (pedido == null) {
            throw new IllegalArgumentException("Pedido não pode ser nulo");
        }

        if (pedido.getCliente() == null) {
            throw new IllegalArgumentException("Cliente do pedido é obrigatório");
        }

        if (pedido.getValorTotal() < 0) {
            throw new IllegalArgumentException("Valor total do pedido não pode ser negativo");
        }

        return pedidoRepository.save(pedido);
    }

    /**
     * Atualiza um pedido existente
     * 
     * @param id               - ID do pedido a ser atualizado
     * @param pedidoAtualizado - Dados atualizados do pedido
     * @return Pedido atualizado
     * @throws IllegalArgumentException se os dados forem inválidos
     * @throws RuntimeException         se o pedido não for encontrado
     */
    public Pedido update(Long id, Pedido pedidoAtualizado) {
        if (pedidoAtualizado == null) {
            throw new IllegalArgumentException("Dados do pedido não podem ser nulos");
        }

        // findById já valida o ID e verifica se existe
        Pedido pedido = findById(id);

        if (pedidoAtualizado.getCliente() != null) {
            pedido.setCliente(pedidoAtualizado.getCliente());
        }

        if (pedidoAtualizado.getDataPedido() != null) {
            pedido.setDataPedido(pedidoAtualizado.getDataPedido());
        }

        if (pedidoAtualizado.getStatus() != null) {
            pedido.setStatus(pedidoAtualizado.getStatus());
        }

        if (pedidoAtualizado.getValorTotal() > 0) {
            pedido.setValorTotal(pedidoAtualizado.getValorTotal());
        } else if (pedidoAtualizado.getValorTotal() < 0) {
            throw new IllegalArgumentException("Valor total do pedido não pode ser negativo");
        }
        // Se valorTotal == 0 (default de double), assume que não foi enviado e mantém o
        // valor atual

        if (pedidoAtualizado.getEnderecoEntrega() != null) {
            pedido.setEnderecoEntrega(pedidoAtualizado.getEnderecoEntrega());
        }

        return pedidoRepository.save(pedido);
    }

    /**
     * Deleta um pedido pelo ID
     * 
     * @param id - ID do pedido a ser deletado
     * @throws IllegalArgumentException se o ID for inválido
     * @throws RuntimeException         se o pedido não for encontrado
     */
    public void delete(Long id) {
        // findById já valida o ID e verifica se existe
        findById(id);
        pedidoRepository.deleteById(id);
    }

    // ============ MÉTODOS ESPECÍFICOS DE E-COMMERCE ============

    /**
     * Altera o status de um pedido
     * Fluxo típico: "Pendente" → "Pago" → "Enviado" → "Entregue"
     * 
     * @param id     - ID do pedido
     * @param status - Novo status
     * @return Pedido com status atualizado
     */
    public Pedido alterarStatus(Long id, String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status não pode ser vazio");
        }

        Pedido pedido = findById(id);
        pedido.setStatus(status.trim());
        return pedidoRepository.save(pedido);
    }

    /**
     * Busca pedidos por status
     * Ex: buscar todos os pedidos "Pendente" ou "Enviado"
     * 
     * @param status - Status a filtrar
     * @return Lista de pedidos com esse status
     */
    public List<Pedido> findByStatus(String status) {
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status não pode ser vazio");
        }
        return pedidoRepository.findByStatus(status.trim());
    }

    /**
     * Busca pedidos de um cliente filtrados por status
     * Ex: pedidos "Entregue" do cliente 5
     * 
     * @param clienteId - ID do cliente
     * @param status    - Status a filtrar
     * @return Lista de pedidos do cliente com esse status
     */
    public List<Pedido> findByClienteIdAndStatus(Long clienteId, String status) {
        if (clienteId == null || clienteId <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido");
        }
        if (status == null || status.trim().isEmpty()) {
            throw new IllegalArgumentException("Status não pode ser vazio");
        }
        return pedidoRepository.findByClienteIdAndStatus(clienteId, status.trim());
    }

    /**
     * FINALIZAR COMPRA (CHECKOUT)
     * Transforma o carrinho em um pedido:
     * 1. Cria um novo Pedido com os dados do cliente
     * 2. Converte cada ItemCarrinho em ItemPedido
     * 3. Calcula o valor total
     * 4. Define status como "Pendente"
     * 5. Limpa o carrinho após criar o pedido
     * 
     * @param carrinho        - Carrinho com os itens a serem comprados
     * @param enderecoEntrega - Endereço de entrega
     * @return Pedido criado
     */
    public Pedido checkout(Carrinho carrinho, String enderecoEntrega) {
        if (carrinho == null) {
            throw new IllegalArgumentException("Carrinho não pode ser nulo");
        }

        if (carrinho.getItens() == null || carrinho.getItens().isEmpty()) {
            throw new IllegalArgumentException("O carrinho está vazio. Adicione itens antes de finalizar a compra");
        }

        if (carrinho.getCliente() == null) {
            throw new IllegalArgumentException("O carrinho precisa estar associado a um cliente");
        }

        // Cria o pedido
        Pedido pedido = new Pedido();
        pedido.setCliente(carrinho.getCliente());
        pedido.setDataPedido(LocalDate.now());
        pedido.setStatus("Pendente");
        pedido.setEnderecoEntrega(enderecoEntrega);

        // Converte cada ItemCarrinho em ItemPedido
        double valorTotal = 0;
        for (ItemCarrinho itemCarrinho : carrinho.getItens()) {
            ItemPedido itemPedido = new ItemPedido();
            itemPedido.setPedido(pedido);
            itemPedido.setProduto(itemCarrinho.getProduto());
            itemPedido.setQuantidade(itemCarrinho.getQuantidade());
            itemPedido.setPrecoPago(itemCarrinho.getPrecoUnitario());

            pedido.getItens().add(itemPedido);
            valorTotal += itemCarrinho.getPrecoUnitario() * itemCarrinho.getQuantidade();
        }

        pedido.setValorTotal(valorTotal);

        // Salva o pedido (cascade salva os ItemPedido automaticamente)
        Pedido pedidoSalvo = pedidoRepository.save(pedido);

        // Limpa o carrinho após o checkout
        carrinho.limparCarrinho();

        return pedidoSalvo;
    }
}
