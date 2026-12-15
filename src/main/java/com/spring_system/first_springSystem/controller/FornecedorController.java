package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.dto.FornecedorRequest;
import com.spring_system.first_springSystem.model.Fornecedor;
import com.spring_system.first_springSystem.repository.FornecedorRepository;
import com.spring_system.first_springSystem.service.FornecedorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorService service;

    public FornecedorController(FornecedorService service){
        this.service = service;
    }

    @GetMapping
    public List <Fornecedor> listar () {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody FornecedorRequest fornecedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(fornecedor));
    }

    @PutMapping
    public Fornecedor atualizar (@RequestBody FornecedorRequest fornecedor) { return service.atualizar(fornecedor);}

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }

}
