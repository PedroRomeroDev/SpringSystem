package com.spring_system.first_springSystem.dto;

public record ClienteRequest (
        Integer id,
        String nmCliente,
        String dsTipoCliente,
        String cdCpfCnpjCliente,
        String cdTelefoneCliente
){}
