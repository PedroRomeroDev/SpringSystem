package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.dto.ClienteRequest;
import com.spring_system.first_springSystem.model.Cliente;
import com.spring_system.first_springSystem.repository.ClienteRepository;
import com.spring_system.first_springSystem.service.ClienteService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteService service;

    public ClienteController (ClienteService service) {
        this.service = service;
    }

    @GetMapping
    public List <Cliente> listar () {
        return service.listar();
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody ClienteRequest cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(cliente));
    }

    @PutMapping
    public Cliente atualizar (@RequestBody ClienteRequest cliente) {
        return service.atualizar(cliente);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
