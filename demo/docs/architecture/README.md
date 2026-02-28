# Guia de Uso - Arquitetura NutriiFormulas

## 📋 Índice
1. [Estrutura do Projeto](#estrutura-do-projeto)
2. [Como Navegar a Documentação](#como-navegar-a-documentação)
3. [Compreendendo as Relações](#compreendendo-as-relações)
4. [Exemplos de Uso](#exemplos-de-uso)

---

## Estrutura do Projeto

```
demo/
├── docs/
│   └── architecture/
│       ├── 📄 README.md (este arquivo)
│       ├── 📄 ER_DIAGRAM.md (Diagrama ER e entidades)
│       └── 📄 MODEL_RELATIONSHIPS.md (Detalhes técnicos das relações)
├── src/main/java/com/nutrii_formulas/
│   ├── models/ (Entidades JPA)
│   │   ├── User_Cliente.java
│   │   ├── Produto.java
│   │   ├── Categoria.java
│   │   ├── Carrinho.java
│   │   ├── ItemCarrinho.java
│   │   ├── Pedido.java
│   │   ├── ItemPedido.java
│   │   └── Pagamento.java
│   ├── repositories/ (Acesso a dados)
│   │   ├── User_ClienteRepository.java
│   │   ├── ProdutoRepository.java
│   │   ├── CategoriaRepository.java
│   │   ├── CarrinhoRepository.java
│   │   ├── ItemDoCarrinhoRepository.java
│   │   ├── PedidoRepository.java
│   │   ├── ItemPedidoRepository.java
│   │   └── PagamentoRepository.java
│   ├── services/ (Lógica de negócio)
│   │   ├── User_ClienteService.java
│   │   ├── ProdutoService.java
│   │   ├── CategoriaService.java
│   │   ├── CarrinhoService.java
│   │   ├── ItemDoCarrinhoService.java
│   │   ├── PedidoService.java
│   │   ├── ItemPedidoService.java
│   │   └── PagamentoService.java
│   └── controllers/ (APIs REST)
│       ├── User_ClienteController.java
│       ├── ProdutoController.java
│       ├── CategoriaController.java
│       ├── CarrinhoController.java
│       ├── ItemDoCarrinhoController.java
│       ├── PedidoController.java
│       ├── ItemPedidoController.java
│       └── PagamentoController.java
└── pom.xml (Dependências Maven)
```

---

## Como Navegar a Documentação

### 📄 ER_DIAGRAM.md
Comece aqui se você quer:
- ✅ Ver o diagrama visual das entidades
- ✅ Entender os atributos de cada tabela
- ✅ Compreender o fluxo de compra
- ✅ Ver os endpoints REST disponíveis

### 📄 MODEL_RELATIONSHIPS.md
Consulte aqui se você quer:
- ✅ Entender as anotações JPA (`@OneToMany`, `@ManyToOne`, etc)
- ✅ Ver como as relações são mapeadas em código
- ✅ Compreender cascade delete e orphan removal
- ✅ Ver padrões avançados

---

## Compreendendo as Relações

### 🔹 Um Cliente, Um Carrinho (1:1)

```
┌─────────────────┐          ┌──────────────┐
│  USER_CLIENTE   │ ◄─────── │   CARRINHO   │
│  id = 1         │   1:1    │  cliente_id  │
│  nomeCompleto   │          │              │
└─────────────────┘          └──────────────┘
```

**Código:**
```java
// Em User_Cliente.java
@OneToOne(mappedBy = "cliente")
private Carrinho carrinho;

// Em Carrinho.java
@OneToOne
@JoinColumn(name = "cliente_id")
private User_Cliente cliente;
```

**Uso:**
```java
User_Cliente cliente = userService.findById(1L);
Carrinho carrinho = cliente.getCarrinho(); // Acesso direto
```

---

### 🔹 Um Carrinho, Vários Itens (1:N)

```
┌──────────────┐          ┌────────────────┐
│   CARRINHO   │ ◄─────── │  ITEMCARRINHO  │
│  id = 1      │   1:N    │  carrinho_id   │
│              │          │  produto_id    │
└──────────────┘          │  quantidade    │
                          └────────────────┘
                                 │
                                 │ N:1
                                 ▼
                          ┌──────────────┐
                          │   PRODUTO    │
                          │  id = 10     │
                          │  nome        │
                          └──────────────┘
```

**Código:**
```java
// Em Carrinho.java
@OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL, orphanRemoval = true)
private List<ItemCarrinho> itens = new ArrayList<>();

// Em ItemCarrinho.java
@ManyToOne
@JoinColumn(name = "carrinho_id")
private Carrinho carrinho;

@ManyToOne
@JoinColumn(name = "produto_id")
private Produto produto;
```

**Uso:**
```java
Carrinho carrinho = carrinhoService.findById(1L);
List<ItemCarrinho> itens = carrinho.getItens();

// Adicionar item
ItemCarrinho novoItem = new ItemCarrinho();
novoItem.setCarrinho(carrinho);
novoItem.setProduto(produtoService.findById(10L));
novoItem.setQuantidade(2);
itemCarrinhoService.salvar(novoItem);

// Remover item
itemCarrinhoService.deletar(itemId);  // Orphan removal automático
```

---

### 🔹 Um Cliente, Vários Pedidos (1:N)

```
┌─────────────────┐          ┌──────────────┐
│  USER_CLIENTE   │ ◄─────── │    PEDIDO    │
│  id = 1         │   1:N    │ cliente_id   │
│  nomeCompleto   │          │ dataPedido   │
└─────────────────┘          │ valorTotal   │
                             └──────────────┘
```

**Código:**
```java
// Em User_Cliente.java
@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Pedido> pedidosList = new ArrayList<>();

// Em Pedido.java
@ManyToOne
@JoinColumn(name = "user_cliente_id")
private User_Cliente cliente;
```

**Uso:**
```java
User_Cliente cliente = userService.findById(1L);
List<Pedido> meusPedidos = cliente.getPedidosList();

// Criar pedido
Pedido novoPedido = new Pedido();
novoPedido.setCliente(cliente);
novoPedido.setDataPedido(LocalDate.now());
novoPedido.setStatus("Pendente");
novoPedido.setValorTotal(150.00);
pedidoService.save(novoPedido);
```

---

### 🔹 Um Pedido, Vários Itens (1:N) + Pagamentos (1:N)

```
                  ┌──────────────┐
      ┌─────────► │  ITEMPEDIDO  │
      │           │  pedido_id   │
      │           │  produto_id  │
      │           └──────────────┘
      │
┌──────────────┐
│    PEDIDO    │
│  id = 5      │
│  statusPago  │
└──────────────┘
      │
      │           ┌──────────────┐
      └─────────► │  PAGAMENTO   │
                  │  pedido_id   │
                  │  tipo        │
                  └──────────────┘
```

**Código:**
```java
// Em Pedido.java
@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
private List<ItemPedido> itens = new ArrayList<>();

// Em ItemPedido.java
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)
private Pedido pedido;

@ManyToOne
@JoinColumn(name = "produto_id", nullable = false)
private Produto produto;

// Em Pagamento.java
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)
private Pedido pedido;
```

**Uso:**
```java
// Finalizar compra (exemplo de transação)
@Transactional
public void finalizarCompra(Long clienteId) {
    // 1. Buscar cliente e seu carrinho
    User_Cliente cliente = userService.findById(clienteId);
    Carrinho carrinho = cliente.getCarrinho();
    
    // 2. Criar pedido
    Pedido pedido = new Pedido();
    pedido.setCliente(cliente);
    pedido.setDataPedido(LocalDate.now());
    pedido.setStatus("Pendente");
    pedido.setValorTotal(carrinho.calcularTotal());
    pedidoService.save(pedido);
    
    // 3. Copiar itens do carrinho para pedido
    for (ItemCarrinho itemCarrinho : carrinho.getItens()) {
        ItemPedido itemPedido = new ItemPedido();
        itemPedido.setPedido(pedido);
        itemPedido.setProduto(itemCarrinho.getProduto());
        itemPedido.setQuantidade(itemCarrinho.getQuantidade());
        itemPedido.setPrecoPago(itemCarrinho.getPrecoUnitario());  // Snapshot do preço
        itemPedidoService.salvar(itemPedido);
    }
    
    // 4. Criar pagamento
    Pagamento pagamento = new Pagamento();
    pagamento.setPedido(pedido);
    pagamento.setTipo("PIX");
    pagamento.setStatus("Pendente");
    pagamento.setDataPagamento(LocalDateTime.now());
    pagamentoService.save(pagamento);
    
    // 5. Limpar carrinho (cascade delete automático)
    carrinhoService.deleteById(carrinho.getId());
}
```

---

## Exemplos de Uso

### 📝 Exemplo 1: Criar um Novo Cliente com Carrinho

```java
@PostMapping("/clientes")
public ResponseEntity<User_Cliente> criarClienteComCarrinho(@RequestBody User_Cliente cliente) {
    // Salvar cliente
    User_Cliente novoCliente = userService.salvar(cliente);
    
    // Criar carrinho para o cliente
    Carrinho carrinho = new Carrinho();
    carrinho.setCliente(novoCliente);
    carrinho.setDataAtualizacao(LocalDateTime.now());
    carrinhoService.salvar(carrinho);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(novoCliente);
}
```

### 📝 Exemplo 2: Adicionar Produto ao Carrinho

```java
@PostMapping("/carrinhos/{carrinhoId}/itens")
public ResponseEntity<ItemCarrinho> adicionarItemCarrinho(
        @PathVariable Long carrinhoId,
        @RequestBody ItemCarrinho itemCarrinho) {
    
    Carrinho carrinho = carrinhoService.findById(carrinhoId)
            .orElseThrow(() -> new RuntimeException("Carrinho não encontrado"));
    
    itemCarrinho.setCarrinho(carrinho);
    ItemCarrinho novoItem = itemCarrinhoService.salvar(itemCarrinho);
    
    return ResponseEntity.status(HttpStatus.CREATED).body(novoItem);
}
```

### 📝 Exemplo 3: Listar Pedidos do Cliente

```java
@GetMapping("/clientes/{clienteId}/pedidos")
public ResponseEntity<List<Pedido>> listarPedidosCliente(@PathVariable Long clienteId) {
    List<Pedido> pedidos = pedidoService.findByClienteId(clienteId);
    return ResponseEntity.ok(pedidos);
}
```

### 📝 Exemplo 4: Atualizar Status do Pedido

```java
@PutMapping("/pedidos/{pedidoId}/status")
public ResponseEntity<Pedido> atualizarStatusPedido(
        @PathVariable Long pedidoId,
        @RequestParam String novoStatus) {
    
    Pedido pedido = pedidoService.findById(pedidoId)
            .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
    
    pedido.setStatus(novoStatus);
    Pedido pedidoAtualizado = pedidoService.update(pedidoId, pedido);
    
    // Se status = "Pago", criar pagamento
    if ("Pago".equals(novoStatus)) {
        Pagamento pagamento = new Pagamento();
        pagamento.setPedido(pedido);
        pagamento.setStatus("Confirmado");
        pagamento.setDataPagamento(LocalDateTime.now());
        pagamentoService.save(pagamento);
    }
    
    return ResponseEntity.ok(pedidoAtualizado);
}
```

---

## ⚠️ Pontos de Atenção

### Cascade Delete
```java
// ✅ CORRETO - Deletar pedido deleta automaticamente seus itens e pagamentos
pedidoService.delete(pedidoId);

// ❌ ERRADO - Não precisar deletar itens manualmente
// itemPedidoService.delete(itemId);
// pagamentoService.delete(pagamentoId);
// Eles são deletados em cascata
```

### Orphan Removal
```java
// ✅ CORRETO - Remover item da lista deleta o item
Carrinho carrinho = carrinhoService.findById(1L);
carrinho.getItens().remove(0);  // Item é deletado automaticamente

// ❌ ERRADO - Não procurar manter referências órfãs
// ItemCarrinho itemOrfão = carrinho.getItens().get(0);
// carrinho.getItens().remove(itemOrfão);
// itemCarrinhoService.save(itemOrfão);  // Erro!
```

### Preço Histórico
```java
// ✅ CORRETO - ItemPedido armazena precoPago (histórico)
ItemPedido itemPedido = new ItemPedido();
itemPedido.setPrecoPago(itemCarrinho.getPrecoUnitario());  // Snapshot

// ❌ ERRADO - Referenciar preço atual do produto
// itemPedido.setPrecoPago(itemCarrinho.getProduto().getPrecoVenda());
// Se o preço do produto mudar, o histórico fica inconsistente
```

---

## 📞 Suporte

Para dúvidas sobre a arquitetura:
1. Consulte **ER_DIAGRAM.md** para visão geral
2. Consulte **MODEL_RELATIONSHIPS.md** para detalhes técnicos
3. Revise os exemplos acima
4. Verifique os comentários no código das entidades

---

**Versão**: 1.0 | **Data**: 20 de fevereiro de 2026 | **Status**: Funcional
