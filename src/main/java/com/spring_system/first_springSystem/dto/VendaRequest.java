package com.spring_system.first_springSystem.dto;

import java.time.LocalDate;

public record VendaRequest (
        Integer id,
        Integer cdCliente,
        String dtVenda,
        String hrVenda,
        String nmFormaPagamentoVenda
) {}
