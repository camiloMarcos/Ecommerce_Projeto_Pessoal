# 🛒 Guia Completo - Sistema de Carrinho com Métodos Específicos

## O Problema: Por que métodos de lista simples NÃO são suficientes?

Em um ecommerce, gerenciar o carrinho envolve **lógica de negócio complexa**, não apenas adicionar/remover itens de uma lista:

❌ **Métodos simples de lista causam problemas:**
```java
carrinho.getItens().add(novo_item);  // ❌ Pode adicionar duplicatas!
carrinho.getItens().remove(item);    // ❌ Perde controle de quantidade
```

✅ **Nossa solução: Métodos específicos com regras de negócio:**
```java
carrinho.adicionarItem(produto, quantidade);  // ✅ Verifica duplicatas
carrinho.removerItem(id_produto);             // ✅ Remove com segurança
```

---

## 📋 Métodos Criados na Classe `Carrinho`

### 1️⃣ **adicionarItem** - Adicionar ou aumentar quantidade
```java
/**
 * Se o produto já existe → aumenta a quantidade
 * Se é novo → adiciona como novo item
 */
carrinho.adicionarItem(produto, 2);
```

**Lógica:**
- Produto novo no carrinho? → Cria novo ItemCarrinho
- Produto já existe? → Incrementa quantidade do existente
- Quantidade inválida (≤ 0)? → Ignora

---

### 2️⃣ **aumentarQuantidade** - Incrementar quantidade de um item
```java
/**
 * Aumenta a quantidade de um produto específico
 */
boolean sucesso = carrinho.aumentarQuantidade(idProduto, 3);
// Retorna true se conseguiu, false se não encontrou o produto
```

---

### 3️⃣ **diminuirQuantidade** - Decrementar quantidade
```java
/**
 * Reduz a quantidade
 * Se chegar a 0 ou menos → remove o item automaticamente
 */
boolean sucesso = carrinho.diminuirQuantidade(idProduto, 1);
```

**Lógica Inteligente:**
- Se quantidade - retirada > 0 → diminui
- Se quantidade - retirada ≤ 0 → remove o item completamente

---

### 4️⃣ **removerItem** - Remover product completamente
```java
/**
 * Remove um produto do carrinho, independente da quantidade
 */
boolean removeu = carrinho.removerItem(idProduto);
```

---

### 5️⃣ **limparCarrinho** - Esvaziar tudo
```java
/**
 * Remove TODOS os itens de uma vez
 */
carrinho.limparCarrinho();
```

---

### 6️⃣ **contemProduto** - Verificar se existe
```java
/**
 * Antes de adicionar, verifica se produto já está no carrinho
 */
if (carrinho.contemProduto(idProduto)) {
    // Já existe, só aumentar quantidade
} else {
    // Novo produto, adicionar
}
```

---

### 7️⃣ **obterQuantidadeItens** - Contar tipos diferentes
```java
/**
 * Retorna quantos tipos DIFERENTES de produtos tem no carrinho
 * (não é a quantidade total, mas a quantidade de linhas)
 */
int tiposDeItens = carrinho.obterQuantidadeItens();
// Se tem 3 iPhone, 2 Samsung, 1 Xiaomi = 3 itens diferentes
```

---

### 8️⃣ **calcularTotal** - Valor total
```java
/**
 * Soma todos os produtos: (preço × quantidade) para cada item
 */
double total = carrinho.calcularTotal();
// Resultado: 3 × 100 + 2 × 50 + 1 × 200 = 500
```

---

### 9️⃣ **obterItem** - Buscar item específico
```java
/**
 * Retorna o ItemCarrinho de um produto específico
 */
ItemCarrinho item = carrinho.obterItem(idProduto);
// Util para verificar informações do item (preço, quantidade do item específico, etc)
```

---

## 🌐 Endpoints HTTP (Rest API)

### 📍 BASE URL
```
http://localhost:8080/carrinhos
```

---

## 🔴 1. ADICIONAR ITEM AO CARRINHO

### Solicitação POST
```http
POST http://localhost:8080/carrinhos/1/adicionar-item
Content-Type: application/json

{
  "idProduto": 5,
  "quantidade": 2
}
```

### O que acontece
- Se produto 5 já existe no carrinho → aumenta quantidade em 2
- Se é novo → adiciona como novo item com quantidade = 2

### Resposta (200 OK)
```json
{
  "id": 1,
  "cliente": { "id": 1, "nome": "João" },
  "itens": [
    {
      "id": 10,
      "produto": { "id": 5, "nome": "Whey Protein", "preco": 89.90 },
      "quantidade": 2,
      "precoUnitario": 89.90,
      "subtotal": 179.80
    }
  ],
  "dataAtualizacao": "2025-02-22T10:30:00"
}
```

### Exemplo com cURL
```bash
curl -X POST http://localhost:8080/carrinhos/1/adicionar-item \
  -H "Content-Type: application/json" \
  -d '{"idProduto": 5, "quantidade": 2}'
```

---

## 🟠 2. AUMENTAR QUANTIDADE DE ITEM

### Solicitação PUT
```http
PUT http://localhost:8080/carrinhos/1/aumentar-item/5
Content-Type: application/json

{
  "quantidade": 1
}
```

### O que acontece
- Procura o produto ID=5 no carrinho
- Aumenta a quantidade em 1
- Se não encontrar → retorna erro 400

---

## 🟡 3. DIMINUIR QUANTIDADE DE ITEM

### Solicitação PUT
```http
PUT http://localhost:8080/carrinhos/1/diminuir-item/5
Content-Type: application/json

{
  "quantidade": 1
}
```

### O que acontece
- Se tinha 2 unidades → fica com 1
- Se tinha 1 unidade → remove o item completamente (vai para 0)
- Se não encontra → retorna erro 400

### Exemplo com cURL
```bash
curl -X PUT http://localhost:8080/carrinhos/1/diminuir-item/5 \
  -H "Content-Type: application/json" \
  -d '{"quantidade": 1}'
```

---

## 🔵 4. REMOVER ITEM DO CARRINHO

### Solicitação DELETE
```http
DELETE http://localhost:8080/carrinhos/1/remover-item/5
```

### O que acontece
- Remove completamente o produto ID=5 do carrinho
- Não importa a quantidade (remove tudo)

### Resposta (200 OK)
```json
{
  "id": 1,
  "itens": [],
  "dataAtualizacao": "2025-02-22T10:35:00"
}
```

### Exemplo com cURL
```bash
curl -X DELETE http://localhost:8080/carrinhos/1/remover-item/5
```

---

## 🟢 5. LIMPAR CARRINHO INTEIRO

### Solicitação DELETE
```http
DELETE http://localhost:8080/carrinhos/1/limpar
```

### O que acontece
- Remove TODOS os itens de uma vez
- Útil quando cliente cancela a compra

### Resposta (200 OK)
```json
{
  "id": 1,
  "itens": [],
  "dataAtualizacao": "2025-02-22T10:40:00"
}
```

---

## 🟣 6. OBTER INFORMAÇÕES DO CARRINHO

### Solicitação GET
```http
GET http://localhost:8080/carrinhos/1/info
```

### Resposta (200 OK)
```json
{
  "quantidadeItens": 3,
  "total": 425.50,
  "itens": [
    {
      "id": 10,
      "produto": { "id": 5, "nome": "Whey Protein", "preco": 89.90 },
      "quantidade": 2,
      "precoUnitario": 89.90,
      "subtotal": 179.80
    },
    {
      "id": 11,
      "produto": { "id": 8, "nome": "Creatina", "preco": 45.90 },
      "quantidade": 1,
      "precoUnitario": 45.90,
      "subtotal": 45.90
    },
    {
      "id": 12,
      "produto": { "id": 12, "nome": "BCAA", "preco": 199.80 },
      "quantidade": 1,
      "precoUnitario": 199.80,
      "subtotal": 199.80
    }
  ]
}
```

---

## 📊 Exemplo Prático Completo - Fluxo de Compra

### Passo 1: Adicionar primeiro produto
```bash
curl -X POST http://localhost:8080/carrinhos/1/adicionar-item \
  -H "Content-Type: application/json" \
  -d '{"idProduto": 5, "quantidade": 2}'
# Resultado: Carrinho tem 2x Whey Protein
```

### Passo 2: Adicionar outro produto
```bash
curl -X POST http://localhost:8080/carrinhos/1/adicionar-item \
  -H "Content-Type: application/json" \
  -d '{"idProduto": 8, "quantidade": 1}'
# Resultado: Carrinho tem 2x Whey Protein + 1x Creatina
```

### Passo 3: Aumentar quantidade do primeiro
```bash
curl -X PUT http://localhost:8080/carrinhos/1/aumentar-item/5 \
  -H "Content-Type: application/json" \
  -d '{"quantidade": 1}'
# Resultado: Carrinho tem 3x Whey Protein + 1x Creatina
```

### Passo 4: Desistir da Creatina
```bash
curl -X DELETE http://localhost:8080/carrinhos/1/remover-item/8
# Resultado: Carrinho tem 3x Whey Protein (removeu a Creatina)
```

### Passo 5: Verificar total
```bash
curl -X GET http://localhost:8080/carrinhos/1/info
# Resultado: quantidadeItens = 1, total = 269.70 (3 × 89.90)
```

---

## 🎯 Comparação: Antes vs Depois

### ❌ ANTES (Métodos simples de lista)
```java
ItemCarrinho novoItem = new ItemCarrinho(carrinho, produto, 2, produto.getPreco());
carrinho.getItens().add(novoItem); // ❌ Adiciona duplicata se já existe!

// Pra remover
carrinho.getItens().remove(item); // ❌ Lose o controle de quantidade

// Não há verificações de negócio
```

### ✅ DEPOIS (Métodos com lógica de negócio)
```java
carrinho.adicionarItem(produto, 2); // ✅ Verifica se já existe
// Se existe: incrementa quantidade
// Se é novo: cria novo item

carrinho.removerItem(idProduto); // ✅ Remove com segurança

// Temos verificações em todos os métodos
```

---

## 🛡️ Regras de Negócio Implementadas

| Regra | Método | Comportamento |
|-------|--------|---------------|
| Produto já existe no carrinho | `adicionarItem()` | Aumenta quantidade ao invés de duplicar |
| Quantidade ≤ 0 | `adicionarItem()`, `aumentarQuantidade()` | Ignora a operação |
| Diminuir quantidade para ≤ 0 | `diminuirQuantidade()` | Remove o item do carrinho |
| Produto não encontrado | `aumentarQuantidade()`, `diminuirQuantidade()` | Retorna false |
| Atualizar carrinho | Todos os métodos | Atualiza `dataAtualizacao` automáticamente |

---

## ✅ Resumo Final

**NÃO use métodos simples de lista!** Use os métodos específicos que criamos:

✅ `adicionarItem()` - Adiciona com inteligência
✅ `aumentarQuantidade()` - Incrementa quantidade
✅ `diminuirQuantidade()` - Decrementa (remove se chegar a 0)
✅ `removerItem()` - Remove completamente
✅ `limparCarrinho()` - Esvazia tudo
✅ `contemProduto()` - Verifica se existe
✅ `calcularTotal()` - Valor total
✅ `obterQuantidadeItens()` - Conta diferentes tipos
✅ `obterItem()` - Busca item específico

Todos com **verificações de negócio**, **validações** e **comentários explicativos**! 🎉
