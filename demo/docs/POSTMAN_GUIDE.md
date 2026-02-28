# 🧪 Guia Prático - Testes com Postman

## ✅ Pré-Requisitos

Antes de começar, verifique:

1. **Postman instalado** (baixe em: https://www.postman.com/downloads/)
2. **Servidor rodando:**
   ```bash
   mvn spring-boot:run
   ```
   Você deve ver: `Started NutriiFormulasApplication`

3. **Porta 8080 liberada:** Acesse no navegador → `http://localhost:8080`

---

## 🚀 Começando (3 Passos)

### Passo 1: Abra o Postman
Clique no ícone do Postman no seu desktop

### Passo 2: Crie uma Nova Request
```
+ New
  ↓
Create new → HTTP Request
```

### Passo 3: Configure a Requisição
- **URL:** `http://localhost:8080/endpoint`
- **Método:** GET, POST, PUT, DELETE
- **Body:** JSON (copie dos exemplos abaixo)

---

## 📋 Testes Práticos (Copy & Paste)

### ✅ Teste 1: VER TODOS OS CLIENTES

**Tipo:** GET  
**URL:** `http://localhost:8080/clientes`  
**Body:** Vazio

**Resultado esperado:**
```json
[]
// Lista vazia no início
```

---

### ✅ Teste 2: CRIAR UM CLIENTE

**Tipo:** POST  
**URL:** `http://localhost:8080/clientes`  
**Headers:** 
- `Content-Type: application/json`

**Body (copie e cole exatamente):**
```json
{
  "nomeCompleto": "Maria Silva",
  "cpf": "12345678900",
  "email": "maria@email.com",
  "senha": "senha123",
  "foneWhatsapp": "11987654321",
  "ativo": true,
  "dataCadastro": "2026-02-21",
  "pais": "Brasil",
  "estado": "SP",
  "cidade": "São Paulo",
  "bairro": "Centro",
  "cep": "01000-000",
  "rua": "Rua A",
  "numero": "100",
  "complemento": "Apto 101",
  "carrinho": null
}
```

**Clique:** Send

**Resultado esperado:** Cliente é criado com ID automático (ex: ID = 1)

---

### ✅ Teste 3: BUSCAR UM CLIENTE ESPECÍFICO

**Tipo:** GET  
**URL:** `http://localhost:8080/clientes/1`  
**Body:** Vazio

**Resultado esperado:** JSON do cliente com ID 1

---

### ✅ Teste 4: VER TODAS AS CATEGORIAS

**Tipo:** GET  
**URL:** `http://localhost:8080/categorias`  
**Body:** Vazio

**Resultado esperado:**
```json
[]
// Vazio no início (dados de teste desativados)
```

---

### ✅ Teste 5: CRIAR UMA CATEGORIA

**Tipo:** POST  
**URL:** `http://localhost:8080/categorias`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "nome": "Para Bebês",
  "descricao": "Fórmulas nutricionais para bebês de 0-12 meses"
}
```

**Resultado esperado:** Categoria criada com ID 1

---

### ✅ Teste 6: CRIAR OUTRO CLIENTE

**Tipo:** POST  
**URL:** `http://localhost:8080/clientes`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "nomeCompleto": "João Santos",
  "cpf": "98765432100",
  "email": "joao@email.com",
  "senha": "senha456",
  "foneWhatsapp": "21987654321",
  "ativo": true,
  "dataCadastro": "2026-02-21",
  "pais": "Brasil",
  "estado": "RJ",
  "cidade": "Rio de Janeiro",
  "bairro": "Copacabana",
  "cep": "20000-000",
  "rua": "Avenida Principal",
  "numero": "500",
  "complemento": "Sala 201",
  "carrinho": null
}
```

**Resultado esperado:** Cliente criado com ID 2

---

### ✅ Teste 7: CRIAR UM PRODUTO

**Tipo:** POST  
**URL:** `http://localhost:8080/produtos`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "nome": "Progomin",
  "descricao": "Fórmula infantil completa",
  "codigoBarras": "7894900001234",
  "disponivel": true,
  "categoria": {
    "id": 1
  },
  "precoCompra": 70.0,
  "precoVenda": 155.0,
  "qtdEstoque": 100,
  "peso": 0.400,
  "marca": "Nestlé",
  "dataValidade": "2027-02-21",
  "alergicos": "Sem especificação"
}
```

**Resultado esperado:** Produto criado com ID 1

---

### ✅ Teste 8: VER TODOS OS PRODUTOS

**Tipo:** GET  
**URL:** `http://localhost:8080/produtos`  
**Body:** Vazio

**Resultado esperado:** Lista com 1 produto (Progomin)

---

### ✅ Teste 9: CRIAR UM CARRINHO

**Tipo:** POST  
**URL:** `http://localhost:8080/carrinhos`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "cliente": {
    "id": 1
  },
  "dataAtualizacao": "2026-02-21T10:30:00"
}
```

**Resultado esperado:** Carrinho criado com ID 1

---

### ✅ Teste 10: ADICIONAR ITEM AO CARRINHO

**Tipo:** POST  
**URL:** `http://localhost:8080/itens-carrinho`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "carrinho": {
    "id": 1
  },
  "produto": {
    "id": 1
  },
  "quantidade": 2,
  "precoUnitario": 155.0
}
```

**Resultado esperado:** ItemCarrinho criado com ID 1

---

### ✅ Teste 11: VER ITEMS DO CARRINHO

**Tipo:** GET  
**URL:** `http://localhost:8080/itens-carrinho`  
**Body:** Vazio

**Resultado esperado:** Lista com 1 item (Progomin x2)

---

### ✅ Teste 12: CRIAR UM PEDIDO

**Tipo:** POST  
**URL:** `http://localhost:8080/pedidos`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "cliente": {
    "id": 1
  },
  "dataPedido": "2026-02-21",
  "status": "Pendente",
  "valorTotal": 310.0,
  "enderecoEntrega": "Rua A, 100 - Apto 101 - São Paulo, SP"
}
```

**Resultado esperado:** Pedido criado com ID 1

---

### ✅ Teste 13: BUSCAR PEDIDOS DE UM CLIENTE

**Tipo:** GET  
**URL:** `http://localhost:8080/pedidos/cliente/1`  
**Body:** Vazio

**Resultado esperado:** Lista com 1 pedido (ID 1)

---

### ✅ Teste 14: CRIAR UM ITEM NO PEDIDO

**Tipo:** POST  
**URL:** `http://localhost:8080/itens-pedido`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "pedido": {
    "id": 1
  },
  "produto": {
    "id": 1
  },
  "quantidade": 2,
  "precoPago": 155.0
}
```

**Resultado esperado:** ItemPedido criado com ID 1

---

### ✅ Teste 15: CRIAR UM PAGAMENTO

**Tipo:** POST  
**URL:** `http://localhost:8080/pagamentos`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "pedido": {
    "id": 1
  },
  "tipo": "PIX",
  "status": "Confirmado",
  "dataPagamento": "2026-02-21T14:30:00"
}
```

**Resultado esperado:** Pagamento criado com ID 1

---

### ✅ Teste 16: ATUALIZAR STATUS DO PEDIDO

**Tipo:** PUT  
**URL:** `http://localhost:8080/pedidos/1`  
**Headers:** `Content-Type: application/json`

**Body:**
```json
{
  "cliente": {
    "id": 1
  },
  "dataPedido": "2026-02-21",
  "status": "Enviado",
  "valorTotal": 310.0,
  "enderecoEntrega": "Rua A, 100 - Apto 101 - São Paulo, SP"
}
```

**Resultado esperado:** Pedido atualizado com novo status

---

### ✅ Teste 17: DELETAR UM CLIENTE

**Tipo:** DELETE  
**URL:** `http://localhost:8080/clientes/2`  
**Body:** Vazio

**Resultado esperado:** Cliente deletado (status 204)

---

## 📊 Fluxo Recomendado de Testes

Siga esta ordem para entender melhor:

```
1. Teste 1  → Ver clientes (vazio)
2. Teste 2  → Criar cliente 1
3. Teste 1  → Ver clientes (agora tem 1)
4. Teste 3  → Buscar cliente 1 (confirma que existe)

5. Teste 5  → Criar categoria
6. Teste 7  → Criar produto (vinculado à categoria)
7. Teste 8  → Ver produtos (agora tem 1)

8. Teste 9  → Criar carrinho (vinculado ao cliente)
9. Teste 10 → Adicionar item ao carrinho
10. Teste 11 → Ver items do carrinho (agora tem 1)

11. Teste 12 → Criar pedido (baseado no carrinho)
12. Teste 13 → Ver pedidos do cliente (agora tem 1)
13. Teste 14 → Adicionar item ao pedido
14. Teste 15 → Criar pagamento
15. Teste 16 → Atualizar status do pedido

16. Teste 6  → Criar cliente 2
17. Teste 17 → Deletar cliente 2
```

---

## 🎯 Dicas Importantes

### 💡 Como Copiar/Colar JSON

1. **Selecione** todo o JSON
2. **Ctrl+C** para copiar
3. Em Postman → aba **Body** → **raw** → **JSON**
4. **Ctrl+V** para colar
5. **Send** para enviar

### 📍 Guardar IDs

Ao criar algo, o sistema retorna um ID:

```json
{
  "id": 1,        ← GUARDE ESTE NÚMERO!
  "nomeCompleto": "Maria Silva",
  ...
}
```

**Use este ID em URLs/requests posteriores:**
```
GET /clientes/1           ← ID 1
POST /carrinhos           ← vincula to cliente ID 1
```

### 🔄 Requisições Relacionadas

Lembre: Você precisa de IDs antes:

```
Passo 1: Criar Cliente (ID = 1)
         ↓
Passo 2: Criar Carrinho (refere ao Cliente 1)
         ↓
Passo 3: Criar Produto (precisa de Categoria antes)
         ↓
Passo 4: Adicionar Item ao Carrinho (refere Carrinho 1 + Produto 1)
```

### ❌ Erros Comuns

| Erro | Solução |
|------|---------|
| `404 Not Found` | URL errada ou servidor não rodando |
| `400 Bad Request` | JSON inválido ou campo faltando |
| `500 Internal Server Error` | ID não existe ou relação quebrada |
| `java.time.format.DateTimeParseException` | Formato de data errado (use `YYYY-MM-DD`) |

---

## 🎮 Desafios (Após os Testes Básicos)

Depois que dominar os testes acima, experimente:

1. **Criar 5 produtos diferentes**
2. **Criar 2 clientes e 2 pedidos cada um**
3. **Adicionar 3 items a um pedido**
4. **Criar 2 pagamentos para o mesmo pedido**
5. **Atualizar o valor total de um pedido**

---

## 📞 Se Algo der Errado

### Servidor não inicia?
```bash
mvn clean install
mvn spring-boot:run
```

### Erro de compilação?
```bash
mvn compile
```

### Porta 8080 ocupada?
```bash
# Windows - Kill processo na porta 8080
netstat -ano | findstr :8080
taskkill /PID [PID_AQUI] /F

# macOS/Linux
lsof -i :8080
kill -9 [PID_AQUI]
```

### Reset dos dados?
Feche o servidor e reabra (dados em memória são perdidos)

---

## 🎓 Próximos Passos

Depois de dominar Postman:

1. Explore os outros endpoints (PUT, DELETE)
2. Leia: `docs/architecture/README.md`
3. Estude: `docs/architecture/MODEL_RELATIONSHIPS.md`
4. Desenvolva novas features!

---

**Bom testing! 🚀**

Versão: 1.0 | Data: 21 de fevereiro de 2026 | Status: ✅ Pronto para Testar
