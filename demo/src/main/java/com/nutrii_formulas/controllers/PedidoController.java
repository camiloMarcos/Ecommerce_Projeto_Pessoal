package com.nutrii_formulas.controllers;

import com.nutrii_formulas.models.Pedido;
import com.nutrii_formulas.services.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // BUSCAR TODOS OS PEDIDOS
    @GetMapping
    public ResponseEntity<List<Pedido>> listarTodos() {
        return ResponseEntity.ok(pedidoService.findAll());
    }

    // BUSCAR PEDIDO POR ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> buscarPorId(@PathVariable Long id) {
        Pedido pedidoId = pedidoService.findById(id);
        return ResponseEntity.ok(pedidoId);
    }

    // BUSCAR PEDIDOS POR CLIENTE
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<List<Pedido>> buscarPorCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(pedidoService.findByClienteId(clienteId));
    }

    // SALVAR/CRIAR NOVO PEDIDO
    @PostMapping
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        return ResponseEntity.ok(pedidoService.save(pedido));
    }

    // ATUALIZAR PEDIDO EXISTENTE
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> atualizar(@PathVariable Long id, @RequestBody Pedido pedidoAtualizado) {
        try {
            Pedido pedido = pedidoService.update(id, pedidoAtualizado);
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETAR PEDIDO POR ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            pedidoService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // ============ ENDPOINTS ESPECÍFICOS DO E-COMMERCE ============

    /**
     * ALTERAR STATUS DO PEDIDO
     * Fluxo: "Pendente" → "Pago" → "Enviado" → "Entregue"
     * 
     * Exemplo: PATCH /pedidos/1/status?status=Pago
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<Pedido> alterarStatus(
            @PathVariable Long id,
            @RequestParam String status) {
        try {
            Pedido pedido = pedidoService.alterarStatus(id, status);
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * BUSCAR PEDIDOS POR STATUS
     * Exemplo: GET /pedidos/status?status=Pendente
     * Retorna todos os pedidos com status "Pendente"
     */
    @GetMapping("/status")
    public ResponseEntity<List<Pedido>> buscarPorStatus(@RequestParam String status) {
        List<Pedido> pedidos = pedidoService.findByStatus(status);
        return ResponseEntity.ok(pedidos);
    }

    /**
     * BUSCAR PEDIDOS DO CLIENTE FILTRADOS POR STATUS
     * Exemplo: GET /pedidos/cliente/5/status?status=Entregue
     * Retorna os pedidos "Entregue" do cliente 5
     */
    @GetMapping("/cliente/{clienteId}/status")
    public ResponseEntity<List<Pedido>> buscarPorClienteEStatus(
            @PathVariable Long clienteId,
            @RequestParam String status) {
        List<Pedido> pedidos = pedidoService.findByClienteIdAndStatus(clienteId, status);
        return ResponseEntity.ok(pedidos);
    }
}
