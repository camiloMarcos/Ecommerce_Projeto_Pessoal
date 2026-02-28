package com.nutrii_formulas.repositories;

import com.nutrii_formulas.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    // Encontrar pedidos por cliente
    List<Pedido> findByClienteId(Long clienteId);

    // Encontrar pedidos por status
    List<Pedido> findByStatus(String status);

    // Encontrar pedidos por cliente e status
    List<Pedido> findByClienteIdAndStatus(Long clienteId, String status);
}
