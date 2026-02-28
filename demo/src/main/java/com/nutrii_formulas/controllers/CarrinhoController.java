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
import org.springframework.web.bind.annotation.RestController;

import com.nutrii_formulas.models.Carrinho;
import com.nutrii_formulas.models.ItemCarrinho;
import com.nutrii_formulas.models.Pedido;
import com.nutrii_formulas.models.Produto;
import com.nutrii_formulas.services.CarrinhoService;
import com.nutrii_formulas.services.PedidoService;
import com.nutrii_formulas.services.ProdutoService;

@RestController
@RequestMapping("/carrinhos")
public class CarrinhoController {

    @Autowired
    private CarrinhoService carrinhoService;

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private PedidoService pedidoService;

    // BUSCAR CARRINHO - listar TODOS
    @GetMapping
    public ResponseEntity<List<Carrinho>> findAll() {
        return ResponseEntity.ok(carrinhoService.findAll());
    }

    // BUSCAR CARRINHO - buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Carrinho> findById(@PathVariable Long id) {
        Carrinho carrinho = carrinhoService.findById(id);
        return ResponseEntity.ok(carrinho);
    }

    // CRIAR / SALVAR
    @PostMapping
    public ResponseEntity<Carrinho> criar(@RequestBody Carrinho carrinho) {
        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    // ATUALIZAR / UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<Carrinho> atualizar(@PathVariable Long id, @RequestBody Carrinho carrinho) {
        return ResponseEntity.ok(carrinhoService.update(id, carrinho));
    }

    // DELETE POR ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        carrinhoService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ============ OPERAÇÕES ESPECÍFICAS DO CARRINHO ============

    /**
     * ADICIONAR ITEM AO CARRINHO
     * 
     * Exemplo de requisição POST:
     * URL: /carrinhos/123/adicionar-item
     * Body JSON:
     * {
     * "idProduto": 5,
     * "quantidade": 2
     * }
     * 
     * Resultado: Se o produto 5 já existe no carrinho, aumenta a quantidade
     * Se é novo, adiciona como novo item
     */

    @PostMapping("/{idCarrinho}/adicionar-item")
    public ResponseEntity<Carrinho> adicionarItem(
            @PathVariable Long idCarrinho,
            @RequestBody ItemRequest itemRequest) {

        // Busca o carrinho e o produto (já lançam exceção se não encontrados)
        Carrinho carrinho = carrinhoService.findById(idCarrinho);
        Produto produto = produtoService.findById(itemRequest.getIdProduto());

        // Usa o método de lógica de negócio para adicionar
        carrinho.adicionarItem(produto, itemRequest.getQuantidade());

        // Salva as mudanças no banco
        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    /**
     * AUMENTAR QUANTIDADE DE UM ITEM
     * 
     * Exemplo de requisição PUT:
     * URL: /carrinhos/123/aumentar-item/5
     * Body JSON:
     * {
     * "quantidade": 3
     * }
     * 
     * Resultado: A quantidade do produto 5 aumenta em 3 unidades
     */
    @PutMapping("/{idCarrinho}/aumentar-item/{idProduto}")
    public ResponseEntity<Carrinho> aumentarQuantidade(
            @PathVariable Long idCarrinho,
            @PathVariable Long idProduto,
            @RequestBody QuantidadeRequest quantidadeRequest) {

        Carrinho carrinho = carrinhoService.findById(idCarrinho);

        // Usa o método para aumentar quantidade
        boolean conseguiu = carrinho.aumentarQuantidade(idProduto, quantidadeRequest.getQuantidade());

        if (!conseguiu) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    /**
     * DIMINUIR QUANTIDADE DE UM ITEM
     * 
     * Exemplo de requisição PUT:
     * URL: /carrinhos/123/diminuir-item/5
     * Body JSON:
     * {
     * "quantidade": 1
     * }
     * 
     * Resultado: A quantidade do produto 5 diminui em 1 unidade
     * Se chegar a 0, o item é removido automaticamente
     */
    @PutMapping("/{idCarrinho}/diminuir-item/{idProduto}")
    public ResponseEntity<Carrinho> diminuirQuantidade(
            @PathVariable Long idCarrinho,
            @PathVariable Long idProduto,
            @RequestBody QuantidadeRequest quantidadeRequest) {

        Carrinho carrinho = carrinhoService.findById(idCarrinho);

        // Usa o método para diminuir quantidade
        boolean conseguiu = carrinho.diminuirQuantidade(idProduto, quantidadeRequest.getQuantidade());

        if (!conseguiu) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    /**
     * REMOVER ITEM DO CARRINHO
     * 
     * Exemplo de requisição DELETE:
     * URL: /carrinhos/123/remover-item/5
     * 
     * Resultado: O produto 5 é completamente removido do carrinho
     */
    @DeleteMapping("/{idCarrinho}/remover-item/{idProduto}")
    public ResponseEntity<Carrinho> removerItem(
            @PathVariable Long idCarrinho,
            @PathVariable Long idProduto) {

        Carrinho carrinho = carrinhoService.findById(idCarrinho);

        // Usa o método para remover item
        boolean conseguiu = carrinho.removerItem(idProduto);

        if (!conseguiu) {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    /**
     * LIMPAR CARRINHO
     * 
     * Exemplo de requisição DELETE:
     * URL: /carrinhos/123/limpar
     * 
     * Resultado: Todos os itens do carrinho são removidos
     */
    @DeleteMapping("/{idCarrinho}/limpar")
    public ResponseEntity<Carrinho> limparCarrinho(@PathVariable Long idCarrinho) {
        Carrinho carrinho = carrinhoService.findById(idCarrinho);
        carrinho.limparCarrinho();

        return ResponseEntity.ok(carrinhoService.save(carrinho));
    }

    /**
     * OBTER INFORMAÇÕES DO CARRINHO
     * 
     * Exemplo de requisição GET:
     * URL: /carrinhos/123/info
     * 
     * Retorna: Informações como quantidade de itens e total
     */
    @GetMapping("/{idCarrinho}/info")
    public ResponseEntity<CarrinhoInfo> obterInfo(@PathVariable Long idCarrinho) {
        Carrinho carrinho = carrinhoService.findById(idCarrinho);

        CarrinhoInfo info = new CarrinhoInfo();
        info.setQuantidadeItens(carrinho.obterQuantidadeItens());
        info.setTotal(carrinho.calcularTotal());
        info.setItens(carrinho.getItens());

        return ResponseEntity.ok(info);
    }

    /**
     * BUSCAR CARRINHO DO CLIENTE
     * 
     * Exemplo de requisição GET:
     * URL: /carrinhos/cliente/5
     * 
     * Retorna: O carrinho do cliente com ID 5
     */
    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<Carrinho> buscarPorCliente(@PathVariable Long clienteId) {
        Carrinho carrinho = carrinhoService.findByClienteId(clienteId);
        return ResponseEntity.ok(carrinho);
    }

    /**
     * FINALIZAR COMPRA (CHECKOUT)
     * Transforma o carrinho em um pedido.
     * 
     * Exemplo de requisição POST:
     * URL: /carrinhos/123/checkout
     * Body JSON:
     * {
     *   "enderecoEntrega": "Rua das Flores, 100 - São Paulo/SP"
     * }
     * 
     * Resultado: Cria um pedido com todos os itens do carrinho,
     *            define status como "Pendente" e limpa o carrinho
     */
    @PostMapping("/{idCarrinho}/checkout")
    public ResponseEntity<Pedido> checkout(
            @PathVariable Long idCarrinho,
            @RequestBody CheckoutRequest checkoutRequest) {

        Carrinho carrinho = carrinhoService.findById(idCarrinho);
        Pedido pedido = pedidoService.checkout(carrinho, checkoutRequest.getEnderecoEntrega());

        // Salva o carrinho limpo
        carrinhoService.save(carrinho);

        return ResponseEntity.ok(pedido);
    }

    // ============ CLASSES AUXILIARES PARA REQUISIÇÕES ============

    /**
     * Classe para receber o endereço de entrega no checkout
     * JSON de exemplo: { "enderecoEntrega": "Rua X, 100" }
     */
    public static class CheckoutRequest {
        private String enderecoEntrega;

        public String getEnderecoEntrega() { return enderecoEntrega; }
        public void setEnderecoEntrega(String enderecoEntrega) { this.enderecoEntrega = enderecoEntrega; }
    }

    /**
     * Classe usada para receber dados do CLIENTE quando adiciona item
     * JSON de exemplo: { "idProduto": 5, "quantidade": 2 }
     */
    public static class ItemRequest {
        private Long idProduto;
        private int quantidade;

        public Long getIdProduto() {
            return idProduto;
        }

        public void setIdProduto(Long idProduto) {
            this.idProduto = idProduto;
        }

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }
    }

    /**
     * Classe usada para receber dados de QUANTIDADE do cliente
     * JSON de exemplo: { "quantidade": 3 }
     */
    public static class QuantidadeRequest {
        private int quantidade;

        public int getQuantidade() {
            return quantidade;
        }

        public void setQuantidade(int quantidade) {
            this.quantidade = quantidade;
        }
    }

    /**
     * Classe para RETORNAR informações do carrinho
     * Exemplo de resposta: { "quantidadeItens": 3, "total": 150.50, "itens": [...]
     * }
     */
    public static class CarrinhoInfo {
        private int quantidadeItens;
        private double total;
        private List<ItemCarrinho> itens;

        public int getQuantidadeItens() {
            return quantidadeItens;
        }

        public void setQuantidadeItens(int quantidadeItens) {
            this.quantidadeItens = quantidadeItens;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(double total) {
            this.total = total;
        }

        public List<ItemCarrinho> getItens() {
            return itens;
        }

        public void setItens(List<ItemCarrinho> itens) {
            this.itens = itens;
        }
    }
}
