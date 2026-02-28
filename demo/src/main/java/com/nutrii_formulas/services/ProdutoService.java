package com.nutrii_formulas.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutrii_formulas.models.Produto;
import com.nutrii_formulas.repositories.ProdutoRepository;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    /**
     * BUSCAR TODOS OS PRODUTOS cadastrados no bd retornado uma lista de produtos,
     * caso não haja nenhum produto cadastrado, lança uma exceção informando que
     * nenhum produto foi encontrado.
     */
    public List<Produto> findAll() {
        List<Produto> listTodosProdutos = produtoRepository.findAll();
        if (listTodosProdutos == null || listTodosProdutos.isEmpty()) {

            throw new RuntimeException("Nenhum produto encontrado no banco de dados");
        }

        return listTodosProdutos;
    }

    /**
     * BUSCAR UM PRODUTO PELO ID, retornara um o produto encontrado, caso o ID seja
     * nulo ou inválido, lança uma IllegalArgumentException (ID é inválido), caso o
     * produto não seja encontrado, lança uma RuntimeException (produto não foi
     * encontrado com o ID fornecido).
     */
    public Produto findById(Long id) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID do produto inválido: deve ser um número positivo");
        }

        Optional<Produto> buscaPorId = produtoRepository.findById(id);

        if (buscaPorId.isEmpty()) {
            throw new RuntimeException("Produto não encontrado com o ID: " + id);
        }

        return buscaPorId.get();
    }

    public Produto save(Produto produto) {
        return produtoRepository.save(produto);
    }

    /*
     * ATUALIZA UM PRODUTO existente no bd,
     * - primeiro verifica seo ID é válido e se o produto existe,
     * - depois valida os dados do produto a ser atualizado,
     * garante que campos obrigatórios não sejam nulos ou vazios, e que os preços e
     * quantidade de estoque sejam válidos. Se tudo estiver correto, o produto é
     * atualizado e salvo no banco de dados.
     * 
     * IllegalArgumentException -> se o ID for inválido ou dados forem inválidos
     * RuntimeException se o produto não for encontrado
     */
    public Produto update(Long id, Produto produtoUp) {

        // Validação do produto a ser atualizado
        if (produtoUp == null) {
            throw new IllegalArgumentException("Dados do produto não podem ser nulos");
        }

        // (o ID é válido, existe?)
        Produto prodExiste = findById(id);

        // Validação de campos obrigatórios (se eu validar no DTO, não preciso validar
        // aqui, mas é bom ter uma validação extra para garantir a integridade dos
        // dados????)
        if (produtoUp.getNome() != null && !produtoUp.getNome().trim().isEmpty()) {
            prodExiste.setNome(produtoUp.getNome());
        } else if (produtoUp.getNome() != null && produtoUp.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do produto não pode ser vazio");
        }

        if (produtoUp.getDescricao() != null && !produtoUp.getDescricao().trim().isEmpty()) {
            prodExiste.setDescricao(produtoUp.getDescricao());
        } else if (produtoUp.getDescricao() != null && produtoUp.getDescricao().trim().isEmpty()) {
            throw new IllegalArgumentException("Descrição do produto não pode ser vazia");
        }

        // Atualizar categoria
        if (produtoUp.getCategoria() != null) {
            prodExiste.setCategoria(produtoUp.getCategoria());
        }

        // Validação e atualização de preços
        if (produtoUp.getPrecoCompra() > 0) {
            prodExiste.setPrecoCompra(produtoUp.getPrecoCompra());
        } else if (produtoUp.getPrecoCompra() != 0) {
            throw new IllegalArgumentException("Preço de compra deve ser maior que zero");
        }

        if (produtoUp.getPrecoVenda() > 0) {
            prodExiste.setPrecoVenda(produtoUp.getPrecoVenda());
        } else if (produtoUp.getPrecoVenda() != 0) {
            throw new IllegalArgumentException("Preço de venda deve ser maior que zero");
        }

        // Validar relação entre preços após atualização
        if (prodExiste.getPrecoVenda() < prodExiste.getPrecoCompra()) {
            throw new IllegalArgumentException("Preço de venda não pode ser menor que o preço de compra");
        }

        // Validação e atualização de quantidade de estoque
        // Nota: int primitivo tem default 0, então se não for enviado, não atualiza
        if (produtoUp.getQtdEstoque() > 0) {
            prodExiste.setQtdEstoque(produtoUp.getQtdEstoque());
        } else if (produtoUp.getQtdEstoque() < 0) {
            throw new IllegalArgumentException("Quantidade de estoque não pode ser negativa");
        }
        // Se qtdEstoque == 0 (default de int), assume que não foi enviado e mantém o
        // valor atual

        // Validação e atualização de peso
        if (produtoUp.getPeso() > 0) {
            prodExiste.setPeso(produtoUp.getPeso());
        } else if (produtoUp.getPeso() != 0) {
            throw new IllegalArgumentException("Peso do produto deve ser maior que zero");
        }

        // Atualizar outros campos opcionais
        if (produtoUp.getCodigoBarras() != null && !produtoUp.getCodigoBarras().trim().isEmpty()) {
            prodExiste.setCodigoBarras(produtoUp.getCodigoBarras());
        }

        if (produtoUp.getMarca() != null && !produtoUp.getMarca().trim().isEmpty()) {
            prodExiste.setMarca(produtoUp.getMarca());
        }

        if (produtoUp.getDataValidade() != null) {
            prodExiste.setDataValidade(produtoUp.getDataValidade());
        }

        if (produtoUp.getAlergicos() != null && !produtoUp.getAlergicos().trim().isEmpty()) {
            prodExiste.setAlergicos(produtoUp.getAlergicos());
        }

        prodExiste.setDisponivel(produtoUp.isDisponivel());

        return produtoRepository.save(prodExiste);
    }

    /*
     * Deleta um produto do banco de dados pelo ID, com validações para garantir que
     * o ID seja válido, que o produto exista antes de tentar deletar. Se o ID for
     * inválido ou o produto não for encontrado, serão lançadas exceções apropriadas
     * para informar o motivo da falha na operação de exclusão.
     */
    public void deleteById(Long id) {
        // findById já valida o ID e verifica se o produto existe
        findById(id);
        produtoRepository.deleteById(id);
    }

    /**
     * Busca produtos por categoria
     * @param categoriaId - ID da categoria
     * @return Lista de produtos da categoria
     */
    public List<Produto> findByCategoriaId(Long categoriaId) {
        if (categoriaId == null || categoriaId <= 0) {
            throw new IllegalArgumentException("ID da categoria inválido: deve ser um número positivo");
        }
        return produtoRepository.findByCategoriaId(categoriaId);
    }

    /**
     * Busca produtos pelo nome (pesquisa parcial, ignora maiúsculas/minúsculas)
     * @param nome - Texto a buscar no nome do produto
     * @return Lista de produtos que contêm o texto no nome
     */
    public List<Produto> findByNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Texto de busca não pode ser vazio");
        }
        return produtoRepository.findByNomeContainingIgnoreCase(nome.trim());
    }

    /**
     * Busca apenas produtos disponíveis para venda
     * @return Lista de produtos disponíveis
     */
    public List<Produto> findDisponiveis() {
        return produtoRepository.findByDisponivelTrue();
    }
}
