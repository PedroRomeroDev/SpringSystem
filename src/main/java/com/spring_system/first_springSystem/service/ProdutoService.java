package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Produto;
import com.spring_system.first_springSystem.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;

    public ProdutoService (ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }
    public List <Produto> listar () { return produtoRepository.findAll();}

    public Produto criar (Produto produto) {
        if(produto.getId() != null && produtoRepository.existsById(produto.getId())){
            throw new ExisteException("Identificador ja utilizado");
        }
        return produtoRepository.save(produto);
    }

    public Produto atualizar (Produto dados) {
        produtoRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Produto nao encontrado"));
        return produtoRepository.save(dados);
    }

    public void deletar (Integer id) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Produto nao encontrado"));
        produtoRepository.delete(produto);
    }

}
