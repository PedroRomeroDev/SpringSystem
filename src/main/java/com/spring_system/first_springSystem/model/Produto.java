package com.spring_system.first_springSystem.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "produto", indexes = {
        @Index(name = "cd_fornecedor_produto",
                columnList = "cd_fornecedor_produto"),
        @Index(name = "cd_categoria_produto",
                columnList = "cd_categoria_produto")})
public class Produto {
    @Id
    @Column(name = "cd_produto", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_fornecedor_produto")
    private Fornecedor cdFornecedorProduto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_categoria_produto")
    private Categoria cdCategoriaProduto;

    @Column(name = "nm_produto", nullable = false, length = 200)
    private String nmProduto;

    @Column(name = "nm_marca_produto", nullable = false, length = 200)
    private String nmMarcaProduto;

    @Column(name = "vl_produto", nullable = false, precision = 10, scale = 2)
    private BigDecimal vlProduto;

    @Column(name = "qt_estoque_produto", nullable = false)
    private Integer qtEstoqueProduto;

    @ColumnDefault("(curdate())")
    @Column(name = "dt_cadastro", nullable = false)
    private LocalDate dtCadastro;

    @PrePersist
    public void prePersist() {
        if (this.dtCadastro == null) {
            this.dtCadastro = LocalDate.now();
        }
    }


}