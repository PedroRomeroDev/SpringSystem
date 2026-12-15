package com.spring_system.first_springSystem.controller;


import com.spring_system.first_springSystem.dto.CategoriaRequest;
import com.spring_system.first_springSystem.model.Categoria;
import com.spring_system.first_springSystem.service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController (CategoriaService service) {
        this.service = service;
    }

    @GetMapping
    public List<Categoria> listar () {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody CategoriaRequest categoria) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(categoria));
    }

    @PutMapping
    public Categoria atualizar (@RequestBody CategoriaRequest categoria ) {
        return service.atualizar(categoria);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }




}
