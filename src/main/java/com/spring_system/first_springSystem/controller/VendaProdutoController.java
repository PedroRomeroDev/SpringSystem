package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.dto.VendaProdutoRequest;
import com.spring_system.first_springSystem.dto.VendaRequest;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.model.VendaProduto;
import com.spring_system.first_springSystem.repository.VendaProdutoRepository;
import com.spring_system.first_springSystem.service.VendaProdutoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vendaProduto")
public class VendaProdutoController {
    private final VendaProdutoService service;

    public VendaProdutoController(VendaProdutoService service) {
        this.service = service;
    }

    @GetMapping
    public List <VendaProduto> listar () {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody VendaProdutoRequest vendaProduto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(vendaProduto));
    }

    @PutMapping
    public VendaProduto atualizar (@RequestBody VendaProdutoRequest vendaProduto) { return service.atualizar(vendaProduto);}

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        return ResponseEntity.noContent().build();
    }

}
