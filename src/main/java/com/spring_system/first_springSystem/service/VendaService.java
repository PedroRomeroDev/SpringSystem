package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.VendaRequest;
import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Cliente;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.repository.ClienteRepository;
import com.spring_system.first_springSystem.repository.VendaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;
    private final ClienteRepository clienteRepository;

    public VendaService(VendaRepository vendaRepository, ClienteRepository clienteRepository) {
        this.vendaRepository = vendaRepository;
        this.clienteRepository = clienteRepository;
    }

    public List <Venda> listar () { return vendaRepository.findAll();}

    public Venda criar (@RequestBody VendaRequest request) {
        if(request.id() != null && vendaRepository.existsById(request.id())){
            throw new ExisteException("Identificador já utilizado");
        }

        Cliente cliente = clienteRepository.findById(request.cdCliente()).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente não encontrado"
        ));

        Venda venda = new Venda();
        venda.setId(request.id());
        venda.setCdClienteVenda(cliente);
        venda.setNmFormaPagamentoVenda(request.nmFormaPagamentoVenda());

        return vendaRepository.save(venda);
    }

    public Venda atualizar (VendaRequest dados) {
        Venda venda = vendaRepository.findById(dados.id()).orElseThrow(() -> new NaoEncontradoException("Venda não encontrada para atualizar"));

        Cliente cliente = clienteRepository.findById(dados.cdCliente()).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Cliente não encontrado"
        ));

        venda.setCdClienteVenda(cliente);
        venda.setNmFormaPagamentoVenda(dados.nmFormaPagamentoVenda());
        return vendaRepository.save(venda);
    }

    public void deletar (Integer id) {
        Venda venda = vendaRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Venda nao encontrada para exclusao"));
        vendaRepository.delete(venda);
    }



}
