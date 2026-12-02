package com.spring_system.first_springSystem.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "venda_produto", indexes = {@Index(name = "cd_venda",
        columnList = "cd_venda")})
public class VendaProduto {
    @EmbeddedId
    private VendaProdutoId id;

    @MapsId("cdProduto")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cd_produto", nullable = false)
    private Produto cdProduto;

    @MapsId("cdVenda")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "cd_venda", nullable = false)
    private Venda cdVenda;

    @Column(name = "qt_produto_venda", nullable = false)
    private Integer qtProdutoVenda;

    @Column(name = "vl_produto_venda", nullable = false, precision = 10, scale = 2)
    private BigDecimal vlProdutoVenda;


}