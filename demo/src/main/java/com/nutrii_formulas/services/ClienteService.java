package com.nutrii_formulas.services;

import java.util.List;
import java.util.Optional;

import com.nutrii_formulas.models.usuario.Cliente;
import com.nutrii_formulas.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Buscar todos
    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    // Buscar por ID
    public Optional<Cliente> findById(Long id) {
        return clienteRepository.findById(id);
    }

    // Salvar
    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // Atualizar
    public Cliente update(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    // Deletar
    public void deleteById(Long id) {
        clienteRepository.deleteById(id);
    }
}
