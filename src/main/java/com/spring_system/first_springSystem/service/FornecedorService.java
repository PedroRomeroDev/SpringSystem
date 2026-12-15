package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.FornecedorRequest;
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

    public Fornecedor criar (FornecedorRequest request) {
        if (request.id() != null && fornecedorRepository.existsById(request.id())){
            throw new ExisteException("Identificador já utilizado");
        }

        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setId(request.id());
        fornecedor.setNmFornecedor(request.nmFornecedor());
        fornecedor.setCdCnpjFornecedor(request.cdCnpjFornecedor());
        fornecedor.setCdTelefoneFornecedor(request.cdTelefoneFornecedor());
        fornecedor.setDsEnderecoFornecedor(request.dsEnderecoFornecedor());

        return fornecedorRepository.save(fornecedor);
    }

    public Fornecedor atualizar (FornecedorRequest dados) {
        fornecedorRepository.findById(dados.id()).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        Fornecedor fornecedor = new Fornecedor();

        fornecedor.setId(dados.id());
        fornecedor.setNmFornecedor(dados.nmFornecedor());
        fornecedor.setCdCnpjFornecedor(dados.cdCnpjFornecedor());
        fornecedor.setCdTelefoneFornecedor(dados.cdTelefoneFornecedor());
        fornecedor.setDsEnderecoFornecedor(dados.dsEnderecoFornecedor());
        return fornecedorRepository.save(fornecedor);
    }

    public void deletar (Integer id) {
        Fornecedor fornecedor = fornecedorRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        fornecedorRepository.delete(fornecedor);
    }

}
