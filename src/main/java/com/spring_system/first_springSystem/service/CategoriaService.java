package com.spring_system.first_springSystem.service;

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

    public Categoria criar (Categoria categoria) {
        if (categoria.getId() != null && categoriaRepository.existsById(categoria.getId())) {
            throw new ExisteException("Identificador já utilizado");
        }
        return categoriaRepository.save(categoria);
    }

    public Categoria atualizar (Categoria dados) {
        categoriaRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        return categoriaRepository.save(dados);
    }

    public void deletar (Integer id) {
        Categoria categoria = categoriaRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Categoria nao encontrada"));
        categoriaRepository.delete(categoria);
    }
}
