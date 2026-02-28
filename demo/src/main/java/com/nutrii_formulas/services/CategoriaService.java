package com.nutrii_formulas.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nutrii_formulas.models.Categoria;
import com.nutrii_formulas.repositories.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    /* Busca todas as categorias cadastradas, return Lista de categorias e RuntimeException se nenhuma categoria for encontrada*/
    public List<Categoria> findAll() {
        List<Categoria> categorias = categoriaRepository.findAll();
        
        if (categorias == null || categorias.isEmpty()) {
            throw new RuntimeException("Nenhuma categoria encontrada no banco de dados");
        }
        
        return categorias;
    } 
    
    /* Busca uma categoria por ID, return Categoria encontrada, IllegalArgumentException se o ID for inválido ou RuntimeException se a categoria não for encontrada */
    public Categoria findById(Long id) {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID da categoria inválido: deve ser um número positivo");
        }
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        
        if (categoria.isEmpty()) {
            throw new RuntimeException("Categoria não encontrada com o ID: " + id);
        }
        
        return categoria.get();
    }
    
    // Salva uma categoria 
     
    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    
    /**
     * Atualiza uma categoria existente - ID da categoria a ser atualizada
     return Categoria atualizada, IllegalArgumentException se os dados forem inválidos ou RuntimeException se a categoria não for encontrada
     */
    public Categoria update(Long id, Categoria categoria) {
        if (categoria == null) {
            throw new IllegalArgumentException("Dados da categoria não podem ser nulos");
        }
        
        Categoria categoriaExistente = findById(id); // findById já valida o ID e verifica se existe
        
        if (categoria.getNome() != null && !categoria.getNome().trim().isEmpty()) {
            categoriaExistente.setNome(categoria.getNome());
        } else if (categoria.getNome() != null && categoria.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da categoria não pode ser vazio");
        }
        
        if (categoria.getDescricao() != null) {
            categoriaExistente.setDescricao(categoria.getDescricao());
        }
        
        return categoriaRepository.save(categoriaExistente);
    }
    
    /* Deleta pelo ID, ID da categoria a ser deletada,  IllegalArgumentException se o ID inválido ou RuntimeException se cat ñ encontrada. */
    public void deleteById(Long id) {
        // findById já valida o ID e verifica se existe
        findById(id);
        categoriaRepository.deleteById(id);
    }

}

