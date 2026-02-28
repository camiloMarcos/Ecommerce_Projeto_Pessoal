# 📊 Guia de Visualização de Diagramas

## Arquivos Disponíveis

### 1. **ER_DIAGRAM_VISUAL.html** ⭐ RECOMENDADO
**Melhor opção para visualizar!**

**Como usar:**
1. Abra o arquivo [ER_DIAGRAM_VISUAL.html](ER_DIAGRAM_VISUAL.html) em qualquer navegador
2. O diagrama será renderizado interativamente
3. Use os botões para:
   - 🖥️ **Tela Cheia** - Visualizar em modo tela cheia
   - ⬇️ **Baixar (SVG)** - Exportar como imagem vetorial
   - 🖨️ **Imprimir** - Gerar PDF
   - 🔄 **Recarregar** - Atualizar a página

**Vantagens:**
- ✅ Visualização interativa e responsiva
- ✅ Renderização em tempo real
- ✅ Botões de zoom integrados
- ✅ Exporta em SVG (alta qualidade)
- ✅ Imprime como PDF
- ✅ Design moderno e profissional

**Funcionalidades:**
- Zoom in/out com botões no canto inferior direito
- Tela cheia para visualização em apresentações
- Resumo visual de todas as entidades
- Lista completa de endpoints REST
- Design responsivo (funciona em mobile também)

---

### 2. **diagram.mmd** 
**Arquivo de código Mermaid puro**

**Como usar:**
1. **No VS Code:**
   - Instale a extensão "Mermaid" (publisher: Markdown Preview Mermaid Support)
   - Abra o arquivo `diagram.mmd` dentro do VS Code
   - A visualização aparece automaticamente

2. **Online (Mermaid Live Editor):**
   - Copie o conteúdo do arquivo
   - Visite: [https://mermaid.live](https://mermaid.live)
   - Cole o código na caixa de edição
   - Veja a renderização em tempo real

3. **Em Markdown (GitHub/GitLab):**
   - Cole o conteúdo dentro de um bloco de código Mermaid:
   ```mermaid
   [conteúdo do arquivo]
   ```

**Vantagens:**
- ✅ Formato portável e padrão
- ✅ Funciona em GitHub/GitLab
- ✅ Fácil de editar e manter
- ✅ Suporte em ferramentas externas

---

### 3. **ER_DIAGRAM.md**
**Documentação com diagrama em Markdown**

Contém:
- Explicação detalhada de cada entidade
- Descritivo completo de atributos
- Relacionamentos documentados
- Fluxo de compra esperado
- Constraints e regras de negócio

---

### 4. **MODEL_RELATIONSHIPS.md**
**Detalhes técnicos das relações JPA**

Contém:
- Tabela de relacionamentos
- Código de mapeamento por entidade
- Padrões de design aplicados
- Exemplos de queries otimizadas
- Notas de desenvolvimento

---

### 5. **README.md**
**Guia completo de uso**

Contém:
- Estrutura do projeto
- Como navegar a documentação
- Exemplos práticos de código
- Pontos de atenção importantes

---

## 🎯 Recomendações por Uso

| Situação | Arquivo Recomendado |
|----------|-------------------|
| Visualizar o diagrama rapidamente | **ER_DIAGRAM_VISUAL.html** |
| Apresentar para stakeholders | **ER_DIAGRAM_VISUAL.html** (tela cheia) |
| Compartilhar em GitHub/GitLab | **diagram.mmd** ou **ER_DIAGRAM.md** |
| Documentação técnica completa | **MODEL_RELATIONSHIPS.md** |
| Primeira vez aprendendo | **README.md** |
| Exportar como imagem (alta qualidade) | **ER_DIAGRAM_VISUAL.html** (baixar SVG) |
| Gerar PDF | **ER_DIAGRAM_VISUAL.html** (imprimir) |
| Editar o diagrama | **diagram.mmd** |

---

## 🚀 Como Exportar o Diagrama

### Exportar como SVG (Vetorial)
1. Abra [ER_DIAGRAM_VISUAL.html](ER_DIAGRAM_VISUAL.html)
2. Clique no botão **⬇️ Baixar (SVG)**
3. Arquivo `nutrii_formulas_arquitetura.svg` será baixado

### Exportar como PDF
1. Abra [ER_DIAGRAM_VISUAL.html](ER_DIAGRAM_VISUAL.html)
2. Clique no botão **🖨️ Imprimir**
3. Na janela de impressão, selecione **"Salvar como PDF"**
4. Escolha o local e salve

### Exportar como PNG (Screenshot)
1. Abra [ER_DIAGRAM_VISUAL.html](ER_DIAGRAM_VISUAL.html)
2. Clique em **🖥️ Tela Cheia**
3. Use a ferramenta screenshot do seu sistema (Windows: `Print Screen`, Mac: `Cmd+Shift+4`)
4. Cole a imagem onde desejar

---

## 📱 Visualizar em Diferentes Dispositivos

### Desktop
- ✅ Abre perfeitamente em todos os navegadores
- ✅ Todos os botões funcionam corretamente
- ✅ Zoom in/out disponível

### Tablet
- ✅ Design responsivo
- ✅ Toque e zoom funcionam
- ✅ Botões ajustados para toque

### Mobile
- ✅ Layout adaptado para telas pequenas
- ⚠️ Recomenda-se rotacionar para modo paisagem
- ⚠️ Zoom pode ser necessário para ver detalhes

---

## 🔧 Navegadores Suportados

| Navegador | ER_DIAGRAM_VISUAL.html | diagram.mmd |
|-----------|----------------------|-----------|
| Chrome | ✅ Totalmente suportado | ✅ Via extensão |
| Firefox | ✅ Totalmente suportado | ✅ Via extensão |
| Safari | ✅ Totalmente suportado | ✅ Via extensão |
| Edge | ✅ Totalmente suportado | ✅ Via extensão |
| Internet Explorer | ⚠️ Parcial | ❌ Não suportado |

---

## 📚 Estrutura de Pastas

```
docs/
└── architecture/
    ├── README.md .............................. Guia de uso
    ├── ER_DIAGRAM.md .......................... Documentação do diagrama
    ├── ER_DIAGRAM_VISUAL.html ................ 🌟 Visualizador interativo
    ├── MODEL_RELATIONSHIPS.md ................ Detalhes técnicos
    └── DIAGRAM_GUIDE.md (este arquivo) ....... Este guia
```

---

## 💡 Dicas Profissionais

### Para Apresentações
```
1. Abra ER_DIAGRAM_VISUAL.html
2. Clique em "Tela Cheia"
3. Use zoom com os botões em baixo à direita
4. Tecla ESC para sair da tela cheia
```

### Para Documentação
```
Use os arquivos .md para incluir em repositórios
GitHub/GitLab renderiza automaticamente
```

### Para Compartilhamento
```
Envie o arquivo HTML por email ou Slack
Destinatário simplesmente abre no navegador
Nenhuma instalação ou configuração necessária
```

### Para Manutenção
```
Edite o arquivo diagram.mmd
Atualize a versão em ER_DIAGRAM.md
Execute as alterações em ER_DIAGRAM_VISUAL.html
```

---

## 🔄 Atualizar o Diagrama

Se precisar fazer alterações:

1. **Edite o arquivo diagram.mmd**
   ```bash
   # Adicione novas entidades ou relacionamentos
   ```

2. **Atualize a sintaxe nos arquivos .md**
   ```markdown
   Copie o conteúdo de diagram.mmd para ER_DIAGRAM.md
   ```

3. **Atualize ER_DIAGRAM_VISUAL.html**
   ```html
   <!-- Encontre a seção <div class="mermaid"> -->
   <!-- Substitua o conteúdo com o novo diagram.mmd -->
   ```

4. **Teste em todos os formatos**
   - Abra HTML no navegador
   - Verifique no VS Code
   - Teste no Mermaid Live Editor

---

## ❓ Perguntas Frequentes

### P: Qual arquivo devo usar para começar?
R: Abra **ER_DIAGRAM_VISUAL.html** em seu navegador. É o mais intuitivo e visual.

### P: Posso editar o diagrama online?
R: Sim! Use o arquivo **diagram.mmd** em [https://mermaid.live](https://mermaid.live)

### P: Como compartilho o diagrama com não-técnicos?
R: Use **ER_DIAGRAM_VISUAL.html** e clique em "Tela Cheia". Fica bem profissional!

### P: Posso usar o SVG em outros documentos?
R: Sim! Baixe clicando em **⬇️ Baixar (SVG)** e insira em Word, PowerPoint, etc.

### P: O diagrama funciona offline?
R: Sim! O arquivo HTML funciona completamente offline. A biblioteca Mermaid está carregada.

---

## 📞 Suporte e Referências

- **Documentação Mermaid:** [https://mermaid.js.org](https://mermaid.js.org)
- **Mermaid Live Editor:** [https://mermaid.live](https://mermaid.live)
- **Referência ER:** [https://mermaid.js.org/syntax/entityRelationshipDiagram.html](https://mermaid.js.org/syntax/entityRelationshipDiagram.html)

---

**Versão**: 1.0 | **Data**: 20 de fevereiro de 2026 | **Status**: ✅ Completo
