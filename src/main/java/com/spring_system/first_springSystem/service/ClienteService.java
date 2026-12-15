package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.exception.ExisteException;
import com.spring_system.first_springSystem.exception.NaoEncontradoException;
import com.spring_system.first_springSystem.model.Cliente;
import com.spring_system.first_springSystem.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService (ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> listar () {
        return clienteRepository.findAll();
    }

    public Cliente criar (Cliente cliente) {
        if (cliente.getId() != null && clienteRepository.existsById(cliente.getId())){
            throw new ExisteException("Identificador já utilizado");
        }
        return clienteRepository.save(cliente);
    }

    public Cliente atualizar (Cliente dados) {
        clienteRepository.findById(dados.getId()).orElseThrow(() -> new NaoEncontradoException("Cliente nao encontrado"));
        return clienteRepository.save(dados);
    }

    public void deletar (Integer id) {
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Cliente nao encontrado"));
        clienteRepository.delete(cliente);
    }
}
