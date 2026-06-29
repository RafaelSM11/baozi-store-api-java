package com.baozistore.api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.baozistore.api.model.Pedido;
import com.baozistore.api.repository.PedidoRepository;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {

    @Autowired
    private PedidoRepository pedidoRepository;

    @GetMapping
    public List<Pedido> listar() {
        return pedidoRepository.findAll();
    }

    @PostMapping
    public Pedido adicionar(@RequestBody Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    // --- MÉTODOS QUE FALTAVAM PARA O TRABALHO ---

    @GetMapping("/{id}")
    public Pedido buscarPorId(@PathVariable Long id) {
        // Busca o pedido pelo ID, se não achar retorna null
        return pedidoRepository.findById(id).orElse(null);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        // Apaga o pedido do banco de dados usando o ID
        pedidoRepository.deleteById(id);
    }
}