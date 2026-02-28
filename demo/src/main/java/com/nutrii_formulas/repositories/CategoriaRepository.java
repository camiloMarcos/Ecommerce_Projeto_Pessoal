package com.nutrii_formulas.repositories;

import org.springframework.stereotype.Repository;
import com.nutrii_formulas.models.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CategoriaRepository extends JpaRepository<Categoria, Long>{

}
