package com.nicolas.exercicio3.service;


import com.nicolas.exercicio3.models.Pedido;
import com.nicolas.exercicio3.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public Pedido Criar(Pedido pedido) { // POST
        return pedidoRepository.save(pedido);
    }

    public List<Pedido> Listar() { // GET ALL
        return pedidoRepository.findAll();
    }

        public Pedido ListarPorId(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    public void Deletar(Long id) {
        pedidoRepository.deleteById(id);
    }

}
