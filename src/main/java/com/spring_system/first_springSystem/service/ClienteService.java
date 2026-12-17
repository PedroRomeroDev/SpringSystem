package com.spring_system.first_springSystem.service;

import com.spring_system.first_springSystem.dto.ClienteRequest;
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

    public Cliente criar (ClienteRequest request) {
        if (request.id() != null && clienteRepository.existsById(request.id())){
            throw new ExisteException("Identificador já utilizado");
        }

        Cliente cliente = new Cliente();
        cliente.setId(request.id());
        cliente.setNmCliente(request.nmCliente());
        cliente.setCdCpfCnpjCliente(request.cdCpfCnpjCliente());
        cliente.setCdTelefoneCliente(request.cdTelefoneCliente());
        cliente.setDsTipoCliente(request.dsTipoCliente());
        return clienteRepository.save(cliente);
    }

    public Cliente atualizar (ClienteRequest dados) {
        clienteRepository.findById(dados.id()).orElseThrow(() -> new NaoEncontradoException("Cliente nao encontrado"));

        Cliente cliente = new Cliente();
        cliente.setId(dados.id());
        cliente.setNmCliente(dados.nmCliente());
        cliente.setCdCpfCnpjCliente(dados.cdCpfCnpjCliente());
        cliente.setCdTelefoneCliente(dados.cdTelefoneCliente());
        cliente.setDsTipoCliente(dados.dsTipoCliente());
        return clienteRepository.save(cliente);
    }

    public void deletar (Integer id) {
        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new NaoEncontradoException("Cliente nao encontrado"));
        clienteRepository.delete(cliente);
    }
}
