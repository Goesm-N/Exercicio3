package com.nicolas.exercicio3.repository;

import com.nicolas.exercicio3.models.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido,Long> {
}
