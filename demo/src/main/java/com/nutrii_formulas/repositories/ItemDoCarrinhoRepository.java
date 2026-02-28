package com.nutrii_formulas.repositories;

import com.nutrii_formulas.models.ItemCarrinho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemDoCarrinhoRepository extends JpaRepository<ItemCarrinho, Long> {
}
