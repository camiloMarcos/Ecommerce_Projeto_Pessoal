package com.nutrii_formulas.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutrii_formulas.models.Produto;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    
    /* Busca um produto pelo código de barras */
    Produto findByCodigoBarras(String codigoBarras);

    /* Busca produtos por categoria */
    List<Produto> findByCategoriaId(Long categoriaId);

    /* Busca produtos por nome (contém o texto, ignora maiúsculas/minúsculas) */
    List<Produto> findByNomeContainingIgnoreCase(String nome);

    /* Busca produtos disponíveis */
    List<Produto> findByDisponivelTrue();
}
