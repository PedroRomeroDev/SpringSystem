package com.spring_system.first_springSystem.controller;
import com.spring_system.first_springSystem.model.Fornecedor;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.repository.VendaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ResponseEntity <?> criar (@RequestBody Venda venda) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vendasRepository.save(venda));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> deletar (@PathVariable Integer id) {
        if (!vendasRepository.existsById(id)){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("mensagem", "Venda não encontrada"));
        }
        Venda venda = vendasRepository.findById(id).orElse(null);
        vendasRepository.deleteById(id);
        return ResponseEntity.status(HttpStatus.GONE).body(Map.of("mensagem", "Venda excluida com sucesso",
                "id", id,
                "cliente", venda.getCdClienteVenda().getNmCliente()
        ));
    }

}
