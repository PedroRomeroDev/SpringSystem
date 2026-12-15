package com.spring_system.first_springSystem.dto;

import java.math.BigDecimal;

public record ProdutoRequest (
    Integer id,
    Integer cdFornecedorProduto,
    Integer cdCategoriaProduto,
    String nmProduto,
    String nmMarcaProduto,
    BigDecimal vlProduto,
    Integer qtEstoqueProduto
) {}
