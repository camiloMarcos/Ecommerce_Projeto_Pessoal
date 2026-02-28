package com.nutrii_formulas.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nutrii_formulas.models.Produto;
import com.nutrii_formulas.services.ProdutoService;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;


    // Buscar todos os produtos
    @GetMapping
    public ResponseEntity<List<Produto>> findAll() {
        List<Produto> todosProdutos = produtoService.findAll();
        return ResponseEntity.ok(todosProdutos);
    }

    // Buscar produto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Produto> findById(@PathVariable Long id) {
        Produto produto = produtoService.findById(id);
        return ResponseEntity.ok(produto);
    }

    // Criar novo produto
    @PostMapping
    public ResponseEntity<Produto> save(@RequestBody Produto produto) {
        Produto novoProduto = produtoService.save(produto);
        return ResponseEntity.ok(novoProduto);
    }

    // Atualizar produto existente
    @PutMapping("/{id}")
    public ResponseEntity<Produto> update(@PathVariable Long id, @RequestBody Produto produtoUp) {
        Produto produtoAtualizado = produtoService.update(id, produtoUp);
            return ResponseEntity.ok(produtoAtualizado);
    }

    // Deletar produto por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        produtoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ============ ENDPOINTS DE BUSCA PARA O E-COMMERCE ============

    /**
     * BUSCAR PRODUTOS POR CATEGORIA
     * Exemplo: GET /produtos/categoria/3
     * Retorna todos os produtos da categoria com ID 3
     */
    @GetMapping("/categoria/{categoriaId}")
    public ResponseEntity<List<Produto>> findByCategoria(@PathVariable Long categoriaId) {
        List<Produto> produtos = produtoService.findByCategoriaId(categoriaId);
        return ResponseEntity.ok(produtos);
    }

    /**
     * BUSCAR PRODUTOS POR NOME (barra de pesquisa)
     * Exemplo: GET /produtos/busca?nome=whey
     * Retorna todos os produtos que contêm "whey" no nome
     */
    @GetMapping("/busca")
    public ResponseEntity<List<Produto>> findByNome(@RequestParam String nome) {
        List<Produto> produtos = produtoService.findByNome(nome);
        return ResponseEntity.ok(produtos);
    }

    /**
     * BUSCAR APENAS PRODUTOS DISPONÍVEIS
     * Exemplo: GET /produtos/disponiveis
     * Retorna todos os produtos com disponivel = true
     */
    @GetMapping("/disponiveis")
    public ResponseEntity<List<Produto>> findDisponiveis() {
        List<Produto> produtos = produtoService.findDisponiveis();
        return ResponseEntity.ok(produtos);
    }
}
