package com.nutrii_formulas.controllers;

import com.nutrii_formulas.models.ItemCarrinho;
import com.nutrii_formulas.services.ItemDoCarrinhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itens-carrinho")
public class ItemDoCarrinhoController {

    @Autowired
    private ItemDoCarrinhoService itemDoCarrinhoService;

    @GetMapping
    public ResponseEntity<List<ItemCarrinho>> listarTodos() {
        return ResponseEntity.ok(itemDoCarrinhoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ItemCarrinho> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(itemDoCarrinhoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<ItemCarrinho> criarItem(@RequestBody ItemCarrinho item) {
        ItemCarrinho novoItem = itemDoCarrinhoService.save(item);
        return ResponseEntity.ok(novoItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ItemCarrinho> atualizar(@PathVariable Long id, @RequestBody ItemCarrinho itemAtualizado) {
        try {
            ItemCarrinho item = itemDoCarrinhoService.update(id, itemAtualizado);
            return ResponseEntity.ok(item);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        try {
            itemDoCarrinhoService.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
// =================== ESTUDAR ESSA PARTE DE CALCULAR SUBTOTAL E LISTAR POR
// CARRINHO ===================
// // Calcular subtotal de um item
// @GetMapping("/{id}/subtotal")
// public ResponseEntity<Double> calcularSubtotal(@PathVariable Long id) {
// try { double subtotal = itemDoCarrinhoService.calcularSubtotal(id);
// return ResponseEntity.ok(subtotal); }
// catch (RuntimeException e) {
// return ResponseEntity.notFound().build(); }
// }
//
// // Listar itens de um carrinho específico
// @GetMapping("/carrinho/{carrinhoId}")
// public ResponseEntity<List<Item>> listarPorCarrinho(@PathVariable Long
// carrinhoId) {
// return ResponseEntity.ok(itemService.listarPorCarrinho(carrinhoId)); }
// }
