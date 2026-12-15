package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.dto.ProdutoRequest;
import com.spring_system.first_springSystem.model.Produto;
import com.spring_system.first_springSystem.service.ProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService service;

    public ProdutoController (ProdutoService service){this.service = service; }

    @GetMapping
    public List <Produto> listar () { return service.listar();}

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody ProdutoRequest produto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(produto));
    }

    @PutMapping
    public Produto atualizar (@RequestBody ProdutoRequest produto) { return service.atualizar(produto);}

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
