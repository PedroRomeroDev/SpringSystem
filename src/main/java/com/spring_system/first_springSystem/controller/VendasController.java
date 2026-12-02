package com.spring_system.first_springSystem.controller;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.repository.VendaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/vendas")
public class VendasController {

    private final VendaRepository vendasRepository;

    public VendasController(VendaRepository vendasRepository) {
        this.vendasRepository = vendasRepository;
    }

    @GetMapping
    public ResponseEntity <?> listar () {
        List<Venda> vendas = vendasRepository.findAll();
        if(vendas.isEmpty()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Nenhuma venda encontrada"));
        }
        return ResponseEntity.ok(vendas);
    }

}
