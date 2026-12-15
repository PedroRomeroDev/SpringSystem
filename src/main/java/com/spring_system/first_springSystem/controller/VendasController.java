package com.spring_system.first_springSystem.controller;
import com.spring_system.first_springSystem.dto.VendaRequest;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.service.VendaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendas")
public class VendasController {

    private final VendaService service;

    public VendasController(VendaService service) {
        this.service = service;
    }

    @GetMapping
    public List <Venda> listar () {return service.listar(); }

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody VendaRequest venda) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(venda));
    }

    @PutMapping
    public Venda atualizar (@RequestBody VendaRequest venda) { return service.atualizar(venda);}

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        return ResponseEntity.noContent().build();
    }

}
