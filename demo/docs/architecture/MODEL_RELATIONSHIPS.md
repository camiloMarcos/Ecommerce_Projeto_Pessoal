# Sumário das Relações Entre Entidades

## Tabela de Relacionamentos

| Entidade 1 | Tipo | Entidade 2 | Descrição | Mapeamento |
|-----------|------|-----------|----------|-----------|
| **USER_CLIENTE** | 1:1 | CARRINHO | Um cliente possui um carrinho | `@OneToOne(mappedBy = "cliente")` em User_Cliente |
| **USER_CLIENTE** | 1:N | PEDIDO | Um cliente realiza vários pedidos | `@OneToMany(mappedBy = "cliente")` em User_Cliente |
| **CARRINHO** | 1:N | ITEMCARRINHO | Um carrinho contém vários itens | `@OneToMany(mappedBy = "carrinho")` em Carrinho |
| **ITEMCARRINHO** | N:1 | PRODUTO | Vários itens referenciam um produto | `@ManyToOne` em ItemCarrinho |
| **PEDIDO** | 1:N | ITEMPEDIDO | Um pedido contém vários itens | `@OneToMany(mappedBy = "pedido")` em Pedido |
| **ITEMPEDIDO** | N:1 | PRODUTO | Vários itens referenciam um produto | `@ManyToOne` em ItemPedido |
| **PEDIDO** | 1:N | PAGAMENTO | Um pedido pode gerar vários pagamentos | `@OneToMany(mappedBy = "pedido")` em Pedido |
| **CATEGORIA** | 1:N | PRODUTO | Uma categoria agrupa vários produtos | `@OneToMany(mappedBy = "categoria")` em Categoria |

---

## Relações por Entidade

### USER_CLIENTE
```java
// Saída
@OneToOne(mappedBy = "cliente")
private Carrinho carrinho;

@OneToMany(mappedBy = "cliente", cascade = CascadeType.ALL, orphanRemoval = true)
private List<Pedido> pedidosList;

// Entrada
CARRINHO.cliente_id → USER_CLIENTE.id
PEDIDO.user_cliente_id → USER_CLIENTE.id
```

### CARRINHO
```java
// Entrada
@OneToOne
@JoinColumn(name = "cliente_id")
private User_Cliente cliente;

// Saída
@OneToMany(mappedBy = "carrinho", cascade = CascadeType.ALL, orphanRemoval = true)
private List<ItemCarrinho> itens;
```

### ITEMCARRINHO
```java
// Entrada (lado N da relação)
@ManyToOne
@JoinColumn(name = "carrinho_id")
private Carrinho carrinho;

@ManyToOne
@JoinColumn(name = "produto_id")
private Produto produto;
```

### PEDIDO
```java
// Entrada
@ManyToOne
@JoinColumn(name = "user_cliente_id")
private User_Cliente cliente;

// Saída
@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
private List<ItemPedido> itens;
```

### ITEMPEDIDO
```java
// Entrada (lado N da relação)
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)
private Pedido pedido;

@ManyToOne
@JoinColumn(name = "produto_id", nullable = false)
private Produto produto;
```

### PAGAMENTO
```java
// Entrada (lado N da relação)
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)
private Pedido pedido;
```

### CATEGORIA
```java
// Saída
@OneToMany(mappedBy = "categoria")
private List<Produto> produtos;
```

### PRODUTO
```java
// Entrada
@ManyToOne
@JoinColumn(name = "categoria_id")
private Categoria categoria;

// Saída (referenciado por)
// ITEMCARRINHO.produto_id → PRODUTO.id
// ITEMPEDIDO.produto_id → PRODUTO.id
```

---

## Cardinality Legend

| Símbolo | Significado |
|---------|-----------|
| `1:1` | Um-para-Um |
| `1:N` | Um-para-Muitos |
| `N:1` | Muitos-para-Um |
| `@ManyToOne` | Muitos referenciam Um |
| `@OneToMany` | Um possui Muitos |
| `@OneToOne` | Um associado a Um |
| `cascade = CascadeType.ALL` | Operações em cascata (delete, merge, etc) |
| `orphanRemoval = true` | Remove entidades órfãs automaticamente |
| `mappedBy = "campo"` | Lado inverso do relacionamento (sem criar coluna FK adicional) |

---

## Padrões Aplicados

### 1. **Relacionamento Bidirecional com Cascade**
Pedido ↔ ItemPedido:
```java
// PEDIDO (lado 1)
@OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL, orphanRemoval = true)
private List<ItemPedido> itens = new ArrayList<>();

// ITEMPEDIDO (lado N)
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)
private Pedido pedido;
```
**Benefício:** Ao deletar um Pedido, seus ItemPedido são deletados automaticamente.

### 2. **Relacionamento Unidirecional (Referência Posterior)**
ItemCarrinho → Produto:
```java
// ITEMCARRINHO
@ManyToOne
@JoinColumn(name = "produto_id")
private Produto produto;

// PRODUTO (não possui referência de volta)
```
**Benefício:** Produto não precisa conhecer ItemCarrinho, mantém entidade limpa.

### 3. **Foreign Key com Constraint NOT NULL**
ItemPedido.pedido:
```java
@ManyToOne
@JoinColumn(name = "pedido_id", nullable = false)  // Obrigatório
private Pedido pedido;
```
**Benefício:** Garante que todo ItemPedido pertence a um Pedido.

### 4. **OneToOne com Mapping Inverso**
Carrinho ← User_Cliente:
```java
// USER_CLIENTE (lado dono da relação - não declara FK)
@OneToOne(mappedBy = "cliente")
private Carrinho carrinho;

// CARRINHO (lado que possui a FK)
@OneToOne
@JoinColumn(name = "cliente_id")
private User_Cliente cliente;
```
**Benefício:** Evita bidireção simétrica, deixa claro que CARRINHO "pertence" a USER_CLIENTE.

---

## Validação de Integridade Referencial

| Relacionamento | Ação | Resultado |
|----------------|------|----------|
| Delete User_Cliente com Carrinho | DELETE (cascade) | Carrinho é deletado, ItemCarrinho deletados |
| Delete User_Cliente com Pedidos | DELETE (cascade) | Pedidos deletados, ItemPedido e Pagamentos deletados |
| Delete Pedido | DELETE (cascade) | ItemPedido deletados, Pagamentos deletados |
| Delete Carrinho | DELETE (cascade) | ItemCarrinho deletados |
| Delete Produto referenciado | DELETE (REJECT por foreign key) | Operação falha se modelo não permitir |

---

## Notas de Desenvolvimento

### ⚠️ Importante
- **ItemPedido vs ItemCarrinho**: ItemPedido armazena `precoPago` (histórico da compra), enquanto ItemCarrinho armazena `precoUnitario` (preço atual).
- **Cascade Delete**: Sempre confirmeu se a deleção em cascata é desejada. Para Pedidos e Carrinhos é apropriado; para Produtos, pode não ser.
- **Índices**: Adicionar índices em foreign keys para melhor performance em queries.

### 🔄 Transações
```java
// Exemplo: Finalizar compra (transacional)
@Transactional
public void finalizarCompra(Long clienteId) {
    // 1. Buscar carrinho
    // 2. Criar pedido
    // 3. Copiar itens para ItemPedido
    // 4. Criar pagamento
    // 5. Limpar carrinho
}
```

### 📊 Query Exemplo
```java
// Buscar pedidos e seus itens carregados (eager loading)
@Query("SELECT p FROM Pedido p JOIN FETCH p.itens WHERE p.cliente.id = ?1")
List<Pedido> findByClienteIdWithItens(Long clienteId);
```

---

## Histórico de Alterações

| Data | Versão | Alteração |
|------|---------|----------|
| 2026-02-20 | 1.0 | Documento inicial - Arquitetura finalizada |

