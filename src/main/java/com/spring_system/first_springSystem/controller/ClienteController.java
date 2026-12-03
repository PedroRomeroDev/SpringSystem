package com.spring_system.first_springSystem.controller;

import com.spring_system.first_springSystem.model.Cliente;
import com.spring_system.first_springSystem.repository.ClienteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController (ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List <Cliente> clientes = clienteRepository.findAll();
        if (clientes.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem","Nenhum cliente encontrado"));
        }
        return ResponseEntity.ok(clientes);
    }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteRepository.save(cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        if (!clienteRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Cliente não encontrado"));
        }
        Cliente cliente = clienteRepository.findById(id).orElse(null);
        clienteRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.GONE).body(Map.of("mensagem", "Cliente excluida com sucesso",
                "id", id,
                "cliente", cliente.getNmCliente()
        ));
    }
}
