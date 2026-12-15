package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.ProdutoRequest;
import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Categoria;
import com.spring_system.first_springSystem.model.Fornecedor;
import com.spring_system.first_springSystem.model.Produto;
import com.spring_system.first_springSystem.repository.CategoriaRepository;
import com.spring_system.first_springSystem.repository.FornecedorRepository;
import com.spring_system.first_springSystem.repository.ProdutoRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Service
public class ProdutoService {
    private final ProdutoRepository produtoRepository;
    private final FornecedorRepository fornecedorRepository;
    private final CategoriaRepository categoriaRepository;

    public ProdutoService (ProdutoRepository produtoRepository, FornecedorRepository fornecedorRepository, CategoriaRepository categoriaRepository) {

        this.produtoRepository = produtoRepository;
        this.fornecedorRepository = fornecedorRepository;
        this.categoriaRepository = categoriaRepository;

    }
    public List <Produto> listar () { return produtoRepository.findAll();}

    public Produto criar (ProdutoRequest request) {
        if(request.id() != null && produtoRepository.existsById(request.id())){
            throw new ExisteException("Identificador ja utilizado");
        }

        Fornecedor fornecedor = fornecedorRepository.findById(request.cdFornecedorProduto()).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        Categoria categoria = categoriaRepository.findById(request.cdCategoriaProduto()).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        Produto produto = new Produto ();
        produto.setId(request.id());
        produto.setCdFornecedorProduto(fornecedor);
        produto.setCdCategoriaProduto(categoria);
        produto.setNmProduto(request.nmProduto());
        produto.setNmMarcaProduto(request.nmMarcaProduto());
        produto.setVlProduto(request.vlProduto());
        produto.setQtEstoqueProduto(request.qtEstoqueProduto());
        return produtoRepository.save(produto);
    }

    public Produto atualizar (ProdutoRequest dados) {
        produtoRepository.findById(dados.id()).orElseThrow(() -> new NaoEncontradoException("Produto nao encontrado"));
        Fornecedor fornecedor = fornecedorRepository.findById(dados.cdFornecedorProduto()).orElseThrow(() -> new NaoEncontradoException("Fornecedor nao encontrado"));
        Categoria categoria = categoriaRepository.findById(dados.cdCategoriaProduto()).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        Produto produto = new Produto ();
        produto.setId(dados.id());
        produto.setCdFornecedorProduto(fornecedor);
        produto.setCdCategoriaProduto(categoria);
        produto.setNmProduto(dados.nmProduto());
        produto.setNmMarcaProduto(dados.nmMarcaProduto());
        produto.setVlProduto(dados.vlProduto());
        produto.setQtEstoqueProduto(dados.qtEstoqueProduto());
        return produtoRepository.save(produto);
    }

    public void deletar (Integer id) {
        Produto produto = produtoRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Produto nao encontrado"));
        produtoRepository.delete(produto);
    }

}
