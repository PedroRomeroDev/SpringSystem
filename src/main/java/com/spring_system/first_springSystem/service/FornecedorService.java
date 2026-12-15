package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Fornecedor;
import com.spring_system.first_springSystem.repository.FornecedorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FornecedorService {

    private final FornecedorRepository fornecedorRepository;

    public FornecedorService (FornecedorRepository fornecedorRepository) {
        this.fornecedorRepository = fornecedorRepository;
    }

    public List<Fornecedor> listar () {
        return fornecedorRepository.findAll();
    }

    public Fornecedor criar (Fornecedor fornecedor) {
        if (fornecedor.getId() != null && fornecedorRepository.existsById(fornecedor.getId())){
            throw new ExisteException("Identificador já utilizado");
        }
        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor atualizar (Fornecedor dados) {
        fornecedorRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        return fornecedorRepository.save(dados);
    }

    public void deletar (Integer id) {
        Fornecedor fornecedor = fornecedorRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        fornecedorRepository.delete(fornecedor);
    }

}
