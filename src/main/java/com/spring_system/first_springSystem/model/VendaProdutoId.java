package com.spring_system.first_springSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class VendaProdutoId implements Serializable {
    @Serial
    private static final long serialVersionUID = 5420119065932909662L;
    @Column(name = "cd_produto", nullable = false)
    private Integer cdProduto;

    @Column(name = "cd_venda", nullable = false)
    private Integer cdVenda;


}