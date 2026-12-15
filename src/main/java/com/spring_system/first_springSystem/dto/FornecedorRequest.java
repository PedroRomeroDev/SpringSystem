package com.spring_system.first_springSystem.dto;

public record FornecedorRequest (
        Integer id,
        String nmFornecedor,
        String cdCnpjFornecedor,
        String cdTelefoneFornecedor,
        String dsEnderecoFornecedor
) {}
