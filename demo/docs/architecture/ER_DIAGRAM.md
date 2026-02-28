# Diagrama de Relações Entre Entidades - NutriiFormulas E-Commerce

## Visão Geral
Este documento descreve a arquitetura do banco de dados para o sistema de e-commerce de fórmulas nutricionais **NutriiFormulas**.

## Diagrama Entidade-Relacionamento (ER)

```mermaid
erDiagram
    USER_CLIENTE ||--o{ PEDIDO : realiza
    USER_CLIENTE ||--|| CARRINHO : possui
    CARRINHO ||--o{ ITEMCARRINHO : contem
    ITEMCARRINHO }o--|| PRODUTO : adiciona
    PEDIDO ||--o{ ITEMPEDIDO : contem
    ITEMPEDIDO }o--|| PRODUTO : inclui
    PEDIDO ||--o{ PAGAMENTO : gera
    CATEGORIA ||--o{ PRODUTO : classifica

    USER_CLIENTE {
        long id PK
        string nomeCompleto
        string cpf
        string email
        string senha
        string foneWhatsapp
        boolean ativo
        date dataCadastro
        string pais
        string estado
        string cidade
        string bairro
        string cep
        string rua
        string numero
        string complemento
    }

    PEDIDO {
        long id PK
        long cliente_id FK
        date dataPedido
        string status
        double valorTotal
        string enderecoEntrega
    }

    ITEMCARRINHO {
        long id PK
        long carrinho_id FK
        long produto_id FK
        int quantidade
        double precoUnitario
    }

    ITEMPEDIDO {
        long id PK
        long pedido_id FK
        long produto_id FK
        int quantidade
        double precoPago
    }

    PAGAMENTO {
        long id PK
        long pedido_id FK
        string tipo
        string status
        datetime dataPagamento
    }

    PRODUTO {
        long id PK
        long categoria_id FK
        string nome
        string descricao
        string codigoBarras
        boolean disponivel
        double precoCompra
        double precoVenda
        int qtdEstoque
        double peso
        string marca
        date dataValidade
        string alergicos
    }

    CATEGORIA {
        long id PK
        string nome
        string descricao
    }

    CARRINHO {
        long id PK
        long cliente_id FK
        datetime dataAtualizacao
    }
```

## Descrição das Entidades

### USER_CLIENTE (Usuário/Cliente)
**Responsabilidade:** Armazenar informações de clientes do sistema.

**Atributos Principais:**
- `id`: ID único do cliente (Primary Key)
- `nomeCompleto`: Nome do cliente
- `cpf`: CPF do cliente (único)
- `email`: Email do cliente (único para login)
- `senha`: Senha criptografada
- `foneWhatsapp`: Telefone para contato
- `ativo`: Flag indicando se cliente está ativo
- `dataCadastro`: Data de registro do cliente

**Endereço:**
- `pais`, `estado`, `cidade`, `bairro`, `cep`, `rua`, `numero`, `complemento`

**Relacionamentos:**
- ✅ 1-1 com **CARRINHO** (via `cliente_id`)
- ✅ 1-N com **PEDIDO** (via `cliente_id`)

---

### CATEGORIA
**Responsabilidade:** Agrupar produtos em categorias para melhor organização e navegação.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `nome`: Nome da categoria (ex: "Pediatria", "Adulto", "Suplementação")
- `descricao`: Descrição da categoria

**Relacionamentos:**
- ✅ 1-N com **PRODUTO** (via `categoria_id`)

---

### PRODUTO
**Responsabilidade:** Armazenar informações dos produtos/fórmulas nutricionais.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `categoria_id`: Foreign Key para CATEGORIA
- `nome`: Nome do produto
- `descricao`: Descrição e especificações
- `codigoBarras`: Código de barras único
- `disponivel`: Flag de disponibilidade
- `precoCompra`: Valor de custo
- `precoVenda`: Valor de venda
- `qtdEstoque`: Quantidade em estoque
- `peso`: Peso do produto
- `marca`: Fabricante
- `dataValidade`: Data de validade
- `alergicos`: Informação sobre alérgicos

**Relacionamentos:**
- ✅ N-1 com **CATEGORIA** (via `categoria_id`)
- ✅ 1-N com **ITEMCARRINHO** (via itemCarrinho.produto_id)
- ✅ 1-N com **ITEMPEDIDO** (via itemPedido.produto_id)

---

### CARRINHO
**Responsabilidade:** Armazenar itens selecionados pelo cliente antes finalizar a compra.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `cliente_id`: Foreign Key para USER_CLIENTE (único - 1-1)
- `dataAtualizacao`: Timestamp da última atualização

**Métodos Utilitários:**
- `calcularTotal()`: Soma o subtotal de todos os itens

**Relacionamentos:**
- ✅ 1-1 com **USER_CLIENTE** (via `cliente_id`)
- ✅ 1-N com **ITEMCARRINHO** (cascade delete - orphan removal)

---

### ITEMCARRINHO
**Responsabilidade:** Representar um produto individual dentro do carrinho de compras.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `carrinho_id`: Foreign Key para CARRINHO
- `produto_id`: Foreign Key para PRODUTO
- `quantidade`: Quantidade de unidades
- `precoUnitario`: Preço unitário do produto no momento da adição

**Métodos Utilitários:**
- `getSubtotal()`: Calcula `precoUnitario * quantidade`

**Relacionamentos:**
- ✅ N-1 com **CARRINHO** (via `carrinho_id`)
- ✅ N-1 com **PRODUTO** (via `produto_id`)

---

### PEDIDO
**Responsabilidade:** Representar uma compra finalizada pelo cliente.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `cliente_id`: Foreign Key para USER_CLIENTE
- `dataPedido`: Data da realização do pedido
- `status`: Status do pedido (Ex: "Pendente", "Pago", "Enviado", "Entregue")
- `valorTotal`: Valor total do pedido
- `enderecoEntrega`: Endereço de entrega (pode diferir do endereço do cliente)

**Relacionamentos:**
- ✅ N-1 com **USER_CLIENTE** (via `cliente_id`)
- ✅ 1-N com **ITEMPEDIDO** (cascade delete - orphan removal)
- ✅ 1-N com **PAGAMENTO**

---

### ITEMPEDIDO
**Responsabilidade:** Representar um produto individual dentro de um pedido finalizado.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `pedido_id`: Foreign Key para PEDIDO (obrigatória)
- `produto_id`: Foreign Key para PRODUTO (obrigatória)
- `quantidade`: Quantidade de unidades no pedido
- `precoPago`: Preço unitário pago (snapshot do preço no momento da compra)

**Observação:** Diferencia-se de ITEMCARRINHO pelo fato de armazenar o preço **pago** (histórico), enquanto o carrinho armazena o preço **atual**.

**Relacionamentos:**
- ✅ N-1 com **PEDIDO** (via `pedido_id`)
- ✅ N-1 com **PRODUTO** (via `produto_id`)

---

### PAGAMENTO
**Responsabilidade:** Registrar informações de transação financeira associada a um pedido.

**Atributos Principais:**
- `id`: ID único (Primary Key)
- `pedido_id`: Foreign Key para PEDIDO (obrigatória)
- `tipo`: Tipo de pagamento (Ex: "Cartão Crédito", "PIX", "Boleto")
- `status`: Status do pagamento (Ex: "Pendente", "Confirmado", "Cancelado")
- `dataPagamento`: Data e hora da transação

**Relacionamentos:**
- ✅ N-1 com **PEDIDO** (via `pedido_id`)

---

## Fluxo de Compra Esperado

```
1. Cliente Login
   ↓
2. Cliente Navega Produtos
   ↓
3. Cliente Adiciona Itens ao CARRINHO
   ↓
4. Cliente Revisa ITEMCARRINHO
   ↓
5. Cliente Finaliza Compra
   ├─ Sistema cria PEDIDO
   ├─ Sistema cria ITEMPEDIDO (cópia de ITEMCARRINHO)
   └─ Sistema cria PAGAMENTO
   ↓
6. PAGAMENTO Processado
   ↓
7. PEDIDO Status Atualizado para "Pago" / "Enviado" / "Entregue"
```

## Constraints e Regras de Negócio

| Entidade | Constraint | Descrição |
|----------|-----------|-----------|
| USER_CLIENTE | PK(id), UNIQUE(cpf), UNIQUE(email) | Cliente identificado por ID, CPF e email únicos |
| PEDIDO | FK(cliente_id), CHECK(valorTotal >= 0) | Cada pedido vinculado a um cliente, valor não-negativo |
| ITEMCARRINHO | FK(carrinho_id), FK(produto_id), CHECK(quantidade > 0) | Itens obrigatoriamente vinculados a carrinho e produto |
| ITEMPEDIDO | FK(pedido_id), FK(produto_id), CHECK(quantidade > 0) | Similar a ITEMCARRINHO, mas para histórico |
| PAGAMENTO | FK(pedido_id), NOT NULL(tipo, status, dataPagamento) | Pagamento obrigatoriamente vinculado a pedido |
| PRODUTO | FK(categoria_id), UNIQUE(codigoBarras), CHECK(qtdEstoque >= 0) | Produto classificado, código único, estoque não-negativo |

## Cascade Delete & Orphan Removal

- **CARRINHO → ITEMCARRINHO**: Ao deletar um carrinho, seus itens são deletados automaticamente
- **PEDIDO → ITEMPEDIDO**: Ao deletar um pedido, seus itens são deletados automaticamente
- **PEDIDO → PAGAMENTO**: Ao deletar um pedido, seus pagamentos são deletados automaticamente

---

## Endpoints REST Disponíveis

### Clientes
- `GET /clientes` - Listar todos
- `GET /clientes/{id}` - Buscar por ID
- `POST /clientes` - Criar
- `PUT /clientes/{id}` - Atualizar
- `DELETE /clientes/{id}` - Deletar

### Produtos
- `GET /produtos` - Listar todos
- `GET /produtos/{id}` - Buscar por ID
- `POST /produtos` - Criar
- `PUT /produtos/{id}` - Atualizar
- `DELETE /produtos/{id}` - Deletar

### Categorias
- `GET /categorias` - Listar todas
- `GET /categorias/{id}` - Buscar por ID
- `POST /categorias` - Criar
- `PUT /categorias/{id}` - Atualizar
- `DELETE /categorias/{id}` - Deletar

### Carrinhos
- `GET /carrinhos` - Listar todos
- `GET /carrinhos/{id}` - Buscar por ID
- `POST /carrinhos` - Criar
- `PUT /carrinhos/{id}` - Atualizar
- `DELETE /carrinhos/{id}` - Deletar

### Itens do Carrinho
- `GET /itens-carrinho` - Listar todos
- `GET /itens-carrinho/{id}` - Buscar por ID
- `POST /itens-carrinho` - Criar
- `PUT /itens-carrinho/{id}` - Atualizar
- `DELETE /itens-carrinho/{id}` - Deletar

### Pedidos
- `GET /pedidos` - Listar todos
- `GET /pedidos/{id}` - Buscar por ID
- `GET /pedidos/cliente/{clienteId}` - Listar pedidos por cliente
- `POST /pedidos` - Criar
- `PUT /pedidos/{id}` - Atualizar
- `DELETE /pedidos/{id}` - Deletar

### Itens do Pedido
- `GET /itens-pedido` - Listar todos
- `GET /itens-pedido/{id}` - Buscar por ID
- `POST /itens-pedido` - Criar
- `PUT /itens-pedido/{id}` - Atualizar
- `DELETE /itens-pedido/{id}` - Deletar

### Pagamentos
- `GET /pagamentos` - Listar todos
- `GET /pagamentos/{id}` - Buscar por ID
- `POST /pagamentos` - Criar
- `PUT /pagamentos/{id}` - Atualizar
- `DELETE /pagamentos/{id}` - Deletar

---

## Tecnologias Utilizadas

- **Framework**: Spring Boot
- **ORM**: Jakarta Persistence (JPA/Hibernate)
- **Build**: Maven
- **Banco de Dados**: H2 (desenvolvimento/teste)
- **Linguagem**: Java 17+

## Versão do Documento
- **Data**: 20 de fevereiro de 2026
- **Versão**: 1.0
- **Status**: Funcional
