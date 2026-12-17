package com.spring_system.first_springSystem.dto;

import java.math.BigDecimal;

public record VendaProdutoRequest(
   Integer id,
   Integer cdProduto,
   Integer cdVenda,
   Integer qtProdutoVenda,
   BigDecimal vlProdutoVenda
) {}
