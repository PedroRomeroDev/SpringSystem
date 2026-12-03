package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.model.Produto;
import com.spring_system.first_springSystem.repository.ProdutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;

    public ProdutoController (ProdutoRepository produtoRepository){
        this.produtoRepository = produtoRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List <Produto> produtos = produtoRepository.findAll();
        if(produtos.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Nenhum produto encontrado"));
        }
        return ResponseEntity.ok(produtos);
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody Produto produto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produtoRepository.save(produto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        if (!produtoRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Produto não encontrado"));
        }
        Produto produto = produtoRepository.findById(id).orElse(null);
        produtoRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.GONE).body(Map.of("mensagem", "Produto excluido com sucesso",
                "id", id,
                "produto", produto.getNmProduto()
        ));
    }
}
