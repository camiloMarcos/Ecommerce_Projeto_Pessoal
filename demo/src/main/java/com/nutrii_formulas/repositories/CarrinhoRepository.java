package com.nutrii_formulas.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nutrii_formulas.models.Carrinho;

import java.util.Optional;

@Repository
public interface CarrinhoRepository extends JpaRepository<Carrinho, Long> {

    // Busca o carrinho de um cliente específico
    Optional<Carrinho> findByClienteId(Long clienteId);
}
