package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.model.VendaProduto;
import com.spring_system.first_springSystem.repository.VendaProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vendaProduto")
public class VendaProdutoController {
    private final VendaProdutoRepository vendaProdutoRepository;

    public VendaProdutoController(VendaProdutoRepository vendaProdutoRepository) {
        this.vendaProdutoRepository = vendaProdutoRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List<VendaProduto> vendasProdutos = vendaProdutoRepository.findAll();
        if(vendasProdutos.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Nenhuma venda produto encontrada"));
        }
        return ResponseEntity.ok(vendasProdutos);
    }
}
