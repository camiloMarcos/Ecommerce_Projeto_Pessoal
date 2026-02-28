# 📖 Como Usar - Guia do Iniciante

> **Aviso de Conteúdo:** Este guia foi escrito para pessoas sem experiência técnica. Se você é desenvolvedor, consulte a pasta `docs/architecture/` para documentação técnica.

---

## 🎯 O Que É Este Projeto?

Imagine que você está criando uma **loja online de comida saudável (fórmulas nutricionais)**. 

Este projeto é como o **"coração" dessa loja** — ele controla:
- 👤 Quem são os clientes
- 🛒 O que está no carrinho de compras
- 📦 Quais produtos estão disponíveis
- 💳 O registro de pagamentos
- 📋 O histórico de pedidos

---

## 🚀 Primeiros Passos - O Que Fazer Agora

### Passo 1: Visualizar o Diagrama (SEM INSTALAR NADA)

1. **Vá para a pasta do projeto:**
   ```
   demo/docs/architecture/
   ```

2. **Abra o arquivo `ER_DIAGRAM_VISUAL.html`** com seu navegador (Chrome, Firefox, Safari, etc)
   - Clique duas vezes no arquivo
   - Ou: clique com botão direito → "Abrir com" → navegador

3. **Você verá um diagrama visual bonito** com todas as tabelas e conexões

**É isso! Agora você tem a visão completa do sistema.**

---

## 📊 Entendendo o Diagrama (Em Português Simples)

### O Que Você Vai Ver

O diagrama mostra **8 caixas (tabelas)** conectadas por linhas:

```
👤 CLIENTE → 🛒 CARRINHO → 📦 ITEM CARRINHO → 🥤 PRODUTO
                                                    ↑
                                            🏷️ CATEGORIA

👤 CLIENTE → 📋 PEDIDO → 📦 ITEM PEDIDO → 🥤 PRODUTO
                    ↘ 💳 PAGAMENTO
```

### Traduzindo Para Linguagem do Dia a Dia

| Termo Técnico | Significado Simples |
|-----------|---------|
| **CLIENTE** | Uma pessoa que compra coisas |
| **CARRINHO** | Onde o cliente coloca coisas antes de comprar |
| **ITEM CARRINHO** | Um produto com quantidade no carrinho |
| **PEDIDO** | Uma compra já finalizada |
| **ITEM PEDIDO** | Um produto com quantidade em uma compra finalizada |
| **PRODUTO** | Uma fórmula nutricional à venda |
| **CATEGORIA** | Tipo de produto (ex: "Para bebês", "Para adultos") |
| **PAGAMENTO** | Registro de como o cliente pagou |

---

## 🎬 Fluxo de Compra (Como Funciona)

Vamos acompanhar o que acontece quando um cliente compra:

### Passo 1️⃣: Cliente entra na loja
```
Sistema cria um CLIENTE e um CARRINHO automático
```

### Passo 2️⃣: Cliente navega os produtos
```
Vê os PRODUTOS agrupados por CATEGORIA
```

### Passo 3️⃣: Cliente adiciona ao carrinho
```
Exemplo: Adiciona 2 unidades de "Progomin"
Sistema cria 1 ITEM CARRINHO com:
  - Produto: Progomin
  - Quantidade: 2
  - Preço: R$ 155,00 cada
```

### Passo 4️⃣: Cliente revisa e finaliza
```
Sistema vê: Cliente quer 2 Progomin (R$ 310,00)
Cria um PEDIDO com:
  - Data: hoje
  - Status: "Pendente"
  - Total: R$ 310,00
```

### Passo 5️⃣: Cliente paga
```
Sistema cria um PAGAMENTO com:
  - Tipo: PIX / Cartão / Boleto
  - Status: "Confirmado"
  - Data: agora
```

### Passo 6️⃣: Pronto!
```
Pedido confirmado ✅
Cliente recebe email com número do pedido
Loja vai separar e enviar
```

---

## 💻 Como Usar o Sistema (Na Prática)

### Opção A: Via Navegador (Mais Fácil)

Se você quer **testar o sistema sem programar:**

1. **Instale o projeto** (primeira vez apenas):
   - Abra PowerShell na pasta do projeto
   - Digite: `mvn spring-boot:run`
   - Aguarde aparecer: "Started NutriiFormulasApplication"

2. **Abra seu navegador** em: `http://localhost:8080`

3. **Teste os endpoints** usando uma ferramenta como:
   - [Postman](https://www.postman.com/downloads/) (fácil visual)
   - [Insomnia](https://insomnia.rest/download) (alternativa)

### Opção B: Via Linha de Comando (Para Corajosos)

Se você quer usar **comandos diretos:**

```bash
# Conseguir todos os clientes
curl http://localhost:8080/clientes

# Conseguir um cliente específico
curl http://localhost:8080/clientes/1

# Criar um novo cliente
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{"nomeCompleto": "João Silva", "email": "joao@email.com"}'
```

---

## 🎓 Aprenda os Conceitos Principais

### Conceito 1: Tabelas (como planilhas no Excel)

Cada **caixa no diagrama** é uma tabela de dados:

```
CLIENTE (tabela)
┌────┬──────────────┬─────────────────┐
│ ID │ Nome         │ Email           │
├────┼──────────────┼─────────────────┤
│ 1  │ Maria Silva  │ maria@email.com │
│ 2  │ João Santos  │ joao@email.com  │
└────┴──────────────┴─────────────────┘
```

### Conceito 2: Relacionamentos (conexões entre tabelas)

Uma linha conecta duas tabelas:

```
CLIENTE (muitos) ←→ PEDIDO (um para cada)

Um cliente pode ter:
- 0 pedidos (ainda não comprou)
- 1 pedido (comprou uma vez)
- 10 pedidos (cliente frequente)
```

### Conceito 3: IDs (código de identificação)

Cada linha em uma tabela tem um **ID único**:

```
Cliente ID 1 = Maria Silva
Cliente ID 2 = João Santos
}

Pedido ID 100 → pertence ao Cliente ID 1
Pedido ID 101 → pertence ao Cliente ID 2
```

---

## 📁 Arquivos Importantes (Onde Está O Quê)

```
demo/
│
├── 📂 docs/
│   └── 📂 architecture/
│       ├── 🌟 ER_DIAGRAM_VISUAL.html ← ABRA ISTO!
│       ├── README.md ← Para mais detalhes
│       ├── diagram.mmd ← Para editar
│       └── (outros arquivos)
│
├── 📂 src/main/java/com/nutrii_formulas/
│   ├── 📂 models/ ← Estruturas de dados (Cliente, Produto, etc)
│   ├── 📂 services/ ← A "lógica" do sistema
│   ├── 📂 controllers/ ← Os "botões" que você clica (endpoints)
│   └── 📂 repositories/ ← Acesso ao banco de dados
│
├── 📂 src/main/resources/
│   ├── application.properties ← Configurações
│   └── data.sql ← Dados de teste
│
└── pom.xml ← Lista de bibliotecas usadas
```

---

## 🔗 Os "Botões" (Endpoints) Que Você Pode Clicar

Cada endpoint é um "botão" que faz algo:

### Clientes 👤
```
GET    /clientes                  → Ver TODOS os clientes
GET    /clientes/1                → Ver cliente número 1
POST   /clientes                  → Criar novo cliente
PUT    /clientes/1                → Atualizar cliente 1
DELETE /clientes/1                → Apagar cliente 1
```

### Produtos 🥤
```
GET    /produtos                  → Ver TODOS os produtos
GET    /produtos/10               → Ver produto número 10
POST   /produtos                  → Adicionar novo produto
PUT    /produtos/10               → Atualizar produto 10
DELETE /produtos/10               → Apagar produto 10
```

### Carrinhos 🛒
```
GET    /carrinhos                 → Ver tous os carrinhos
POST   /carrinhos                 → Criar novo carrinho
PUT    /carrinhos/1               → Atualizar carrinho 1
DELETE /carrinhos/1               → Limpar carrinho 1
```

### Pedidos 📋
```
GET    /pedidos                   → Ver TODOS os pedidos
GET    /pedidos/1                 → Ver pedido número 1
GET    /pedidos/cliente/1         → Ver pedidos do cliente 1
POST   /pedidos                   → Criar novo pedido
PUT    /pedidos/1                 → Atualizar pedido 1
DELETE /pedidos/1                 → Apagar pedido 1
```

E mais: `/itens-carrinho`, `/itens-pedido`, `/pagamentos`, `/categorias`

---

## 🛠️ Tarefas Comuns (Como Fazer)

### Tarefa 1: Criar um Cliente

**Via Postman/Insomnia:**
1. Novo → Request
2. Tipo: POST
3. URL: `http://localhost:8080/clientes`
4. Abas → Body → JSON:
```json
{
  "nomeCompleto": "Ana Silva",
  "cpf": "12345678900",
  "email": "ana@email.com",
  "senha": "senha123",
  "foneWhatsapp": "11999999999",
  "ativo": true,
  "dataCadastro": "2026-02-20",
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
5. Send
6. Pronto! Cliente criado com ID automático

### Tarefa 2: Ver Todos os Pedidos

**Via navegador:**
1. Abra: `http://localhost:8080/pedidos`
2. Será exibido um JSON com todos

**Via Postman:**
1. GET
2. URL: `http://localhost:8080/pedidos`
3. Send

### Tarefa 3: Criar um Pedido

Similar à Tarefa 1, mas:
- Tipo: POST
- URL: `http://localhost:8080/pedidos`
- Body: com dados do pedido

---

## ⚠️ Coisas Importantes (Não Esqueça)

### ✅ FAÇA:
- Salve os IDs que receber (você vai precisar depois)
- Use o formato JSON correto
- Verifique se o servidor está rodando (porta 8080)
- Comece pelo `ER_DIAGRAM_VISUAL.html` para entender

### ❌ NÃO FAÇA:
- Não feche o servidor sem avisar (`Ctrl+C`)
- Não tente criar sem entender (leia o diagrama primeiro)
- Não invente nomes de endpoints (use os listados acima)
- Não apague todos os dados de teste (você vai precisar deles)

---

## 🎬 Resumo Executivo (30 segundos)

Este é um **sistema de e-commerce** com:
- 8 tabelas conectadas
- 32 "botões" (endpoints) para usar
- Controla clientes, produtos, carrinhos, pedidos e pagamentos

**Para usar:**
1. Abra `ER_DIAGRAM_VISUAL.html` para ver o diagrama
2. Inicie o servidor: `mvn spring-boot:run`
3. Use Postman/Insomnia para testar os endpoints
4. Leia a documentação se tiver dúvidas

**Resultado:** Um sistema funcional pronto para ser expandido! 🚀

---

## 📞 Próximos Passos

### Se você quer ENTENDER mais:
→ Leia: `docs/architecture/README.md`

### Se você quer EDITAR o diagrama:
→ Edite: `docs/architecture/diagram.mmd`

### Se você quer ADICIONAR uma nova tabela:
→ Consulte: `docs/architecture/MODEL_RELATIONSHIPS.md`

### Se você é DESENVOLVEDOR:
→ Comece por: `docs/architecture/ER_DIAGRAM.md`

---

## ❓ FAQ (Perguntas Frequentes)

### P: Por que 8 tabelas? Não era mais simples com menos?
R: Cada tabela tem um propósito. Separar os dados facilita manutenção e evita repetição.

### P: Porque dois tipos de "Item" (ItemCarrinho e ItemPedido)?
R: ItemCarrinho é dinâmico (muda de preço). ItemPedido é histórico (sempre o preço que pagou).

### P: Posso adicionar novas tabelas?
R: Sim! Crie a classe Java, depois configure no banco. Consulte a documentação técnica.

### P: Onde o arquivo está armazenado?
R: Em um banco de dados (padrão: H2 em memória, sai ao reiniciar).

### P: Como não perder os dados?
R: Configure para PostgreSQL ou MySQL (ficheiro `application.properties`).

### P: Posso usar via App Mobile?
R: Sim! Os endpoints funcionam de qualquer lugar que faz HTTP requests.

---

**Versão**: 1.0 | **Data**: 20 de fevereiro de 2026 | **Para**: Iniciantes | **Status**: ✅ Pronto
