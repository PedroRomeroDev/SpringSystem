package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.model.Categoria;
import com.spring_system.first_springSystem.repository.CategoriaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController (CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List<Categoria> categorias = categoriaRepository.findAll();
        if (categorias.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Nenhuma categoria encontrada"));
        }
        return ResponseEntity.ok(categorias);
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody Categoria categoria) {
        return ResponseEntity.status(HttpStatus.CREATED).body(categoriaRepository.save(categoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        if (!categoriaRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Categoria não encontrada"));
        }
        Categoria categoria = categoriaRepository.findById(id).orElse(null);
        categoriaRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.GONE).body(Map.of("mensagem", "Categoria excluida com sucesso",
                "id", id,
                "categoria", categoria.getNmCategoria()));
    }
}
