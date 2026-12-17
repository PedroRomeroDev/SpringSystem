package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.VendaProdutoRequest;
import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Produto;
import com.spring_system.first_springSystem.model.Venda;
import com.spring_system.first_springSystem.model.VendaProduto;
import com.spring_system.first_springSystem.model.VendaProdutoId;
import com.spring_system.first_springSystem.repository.ProdutoRepository;
import com.spring_system.first_springSystem.repository.VendaProdutoRepository;
import com.spring_system.first_springSystem.repository.VendaRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaProdutoService {

    private final VendaProdutoRepository vendaProdutoRepository;
    private final VendaRepository vendaRepository;
    private final ProdutoRepository produtoRepository;

    public VendaProdutoService (VendaProdutoRepository vendaProdutoRepository, VendaRepository vendaRepository, ProdutoRepository produtoRepository) {
        this.vendaProdutoRepository = vendaProdutoRepository;
        this.vendaRepository = vendaRepository;
        this.produtoRepository = produtoRepository;

    }

    public List <VendaProduto> listar () { return vendaProdutoRepository.findAll(); }

    @Transactional
    public VendaProduto criar (VendaProdutoRequest request) {
        VendaProdutoId id = new VendaProdutoId();
        id.setCdProduto(request.cdProduto());
        id.setCdVenda(request.cdVenda());

        if (vendaProdutoRepository.existsById(id)) {
            throw new ExisteException("Produto já adicionado nesta venda");
        }

        Venda venda = vendaRepository.findById(request.cdVenda()).orElseThrow(() -> new NaoEncontradoException("Venda não encontrada"));
        Produto produto = produtoRepository.findById(request.cdProduto()).orElseThrow(() -> new NaoEncontradoException("Produto não encontrado"));

        if (request.qtProdutoVenda() == null || request.qtProdutoVenda() <= 0 || request.qtProdutoVenda() > produto.getQtEstoqueProduto()){
            throw new IllegalArgumentException("Quantidade inválida ou estoque insuficiente");
        }

        produto.setQtEstoqueProduto(produto.getQtEstoqueProduto() - request.qtProdutoVenda());

        VendaProduto vendaProduto = new VendaProduto();
        vendaProduto.setId(id);
        vendaProduto.setCdVenda(venda);
        vendaProduto.setCdProduto(produto);
        vendaProduto.setQtProdutoVenda(request.qtProdutoVenda());
        vendaProduto.setVlProdutoVenda(produto.getVlProduto());

        return vendaProdutoRepository.save(vendaProduto);
    }

    @Transactional
    public VendaProduto atualizar (VendaProdutoRequest dados) {
        VendaProdutoId id = new VendaProdutoId();
        id.setCdProduto(dados.cdProduto());
        id.setCdVenda(dados.cdVenda());

        VendaProduto vendaProduto = vendaProdutoRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Venda Produto não encontrada"));

        Produto produto = vendaProduto.getCdProduto();

        int diferenca = dados.qtProdutoVenda() - vendaProduto.getQtProdutoVenda();

        if (dados.qtProdutoVenda() <= 0 || diferenca > produto.getQtEstoqueProduto()){
            throw new IllegalArgumentException("Quantidade inválida ou estoque insuficiente");
        }

        produto.setQtEstoqueProduto(produto.getQtEstoqueProduto() + diferenca);
        vendaProduto.setQtProdutoVenda(dados.qtProdutoVenda());

        produtoRepository.save(produto);
        return vendaProdutoRepository.save(vendaProduto);
    }

    public void deletar (Integer cdVenda, Integer cdProduto) {
        VendaProdutoId id = new VendaProdutoId();
        id.setCdVenda(cdVenda);
        id.setCdProduto(cdProduto);
        VendaProduto vendaProduto = vendaProdutoRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Venda Produto nao encontrada"));
        vendaProdutoRepository.delete(vendaProduto);
    }
}
