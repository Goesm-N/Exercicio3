package com.nicolas.exercicio3.controller;


import com.nicolas.exercicio3.models.Pedido;
import com.nicolas.exercicio3.repository.PedidoRepository;
import com.nicolas.exercicio3.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Pedidos")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @PostMapping
    public Pedido Criar(@RequestBody Pedido pedido) {
        return  pedidoService.Criar(pedido);
    }

    @GetMapping
    public List<Pedido> Listar(){
        return pedidoService.Listar();
    }

    @GetMapping("/{id}")
    public Pedido ListarPorId(@PathVariable Long id){
        return pedidoService.ListarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void Excluir(@PathVariable Long id){
        pedidoService.Deletar(id);
    }

}
