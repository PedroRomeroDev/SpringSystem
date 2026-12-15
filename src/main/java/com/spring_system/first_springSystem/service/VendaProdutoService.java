package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.VendaProduto;
import com.spring_system.first_springSystem.model.VendaProdutoId;
import com.spring_system.first_springSystem.repository.VendaProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VendaProdutoService {

    private final VendaProdutoRepository vendaProdutoRepository;

    public VendaProdutoService (VendaProdutoRepository vendaProdutoRepository) {
        this.vendaProdutoRepository = vendaProdutoRepository;
    }

    public List <VendaProduto> listar () { return vendaProdutoRepository.findAll(); }

    public VendaProduto criar (VendaProduto vendaProduto) {
        if(vendaProduto.getId() != null && vendaProdutoRepository.existsById(vendaProduto.getId())){
            throw new ExisteException("Identificador já utilizado");
        }
        return vendaProdutoRepository.save(vendaProduto);
    }

    public VendaProduto atualizar (VendaProduto dados) {
        VendaProduto vendaProduto = vendaProdutoRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Venda Produto nao encontrada"));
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
