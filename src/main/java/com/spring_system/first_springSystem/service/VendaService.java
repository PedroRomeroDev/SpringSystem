package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.repository.VendaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class VendaService {

    private final VendaRepository vendaRepository;

    public VendaService(VendaRepository vendaRepository) {
        this.vendaRepository = vendaRepository;
    }

    public List <Venda> listar () { return vendaRepository.findAll();}

    public Venda criar (@RequestBody Venda venda) {
        if(venda.getId() != null & vendaRepository.existsById(venda.getId())){
            throw new ExisteException("Identificador já utilizado");
        }
        return vendaRepository.save(venda);
    }

    public Venda atualizar (Venda dados) {
        Venda venda = vendaRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Venda nao encontrada para atualizar"));
        return vendaRepository.save(dados);
    }

    public void deletar (Integer id) {
        Venda venda = vendaRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Venda nao encontrada para exclusao"));
        vendaRepository.delete(venda);
    }



}
