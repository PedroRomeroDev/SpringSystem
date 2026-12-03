package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.model.Fornecedor;
import com.spring_system.first_springSystem.repository.FornecedorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/fornecedores")
public class FornecedorController {

    private final FornecedorRepository fornecedorRepository;

    public FornecedorController(FornecedorRepository fornecedorRepository){
        this.fornecedorRepository = fornecedorRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List<Fornecedor> fornecedores = fornecedorRepository.findAll();
        if (fornecedores.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Nenhum fornecedor encontrado"));
        }
        return ResponseEntity.ok(fornecedores);
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody Fornecedor fornecedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fornecedorRepository.save(fornecedor));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        if (!fornecedorRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Fornecedor não encontrado"));
        }
        Fornecedor fornecedor = fornecedorRepository.findById(id).orElse(null);
        fornecedorRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.GONE).body(Map.of("mensagem", "Fornecedor excluido com sucesso",
                "id", id,
                "fornecedor", fornecedor.getNmFornecedor()
        ));
    }

}
