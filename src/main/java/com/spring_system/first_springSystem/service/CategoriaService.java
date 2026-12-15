package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.CategoriaRequest;
import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Categoria;
import com.spring_system.first_springSystem.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService (CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List <Categoria> listar () {
        return categoriaRepository.findAll();
    }

    public Categoria criar (CategoriaRequest request) {
        if (request.id() != null && categoriaRepository.existsById(request.id())) {
            throw new ExisteException("Identificador já utilizado");
        }
        Categoria categoria = new Categoria();
        categoria.setId(request.id());
        categoria.setNmCategoria(request.nmCategoria());
        return categoriaRepository.save(categoria);
    }

    public Categoria atualizar (CategoriaRequest dados) {
        categoriaRepository.findById(dados.id()).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        Categoria categoria = new Categoria();
        categoria.setId(dados.id());
        categoria.setNmCategoria(dados.nmCategoria());
        return categoriaRepository.save(categoria);
    }

    public void deletar (Integer id) {
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        categoriaRepository.delete(categoria);
    }
}
