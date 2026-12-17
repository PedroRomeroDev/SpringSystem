package com.spring_system.first_springSystem.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;

import java.time.Instant;
import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "venda", indexes = {@Index(name = "cd_cliente_venda",
        columnList = "cd_cliente_venda")})
public class Venda {
    @Id
    @Column(name = "cd_venda", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_cliente_venda")
    private Cliente cdClienteVenda;

    @ColumnDefault("(curdate())")
    @Column(name = "dt_venda", nullable = false)
    private LocalDate dtVenda;

    @ColumnDefault("CURRENT_TIMESTAMP(6)")
    @Column(name = "hr_venda", nullable = false)
    private Instant hrVenda;

    @Column(name = "nm_forma_pagamento_venda", length = 30)
    private String nmFormaPagamentoVenda;

    @PrePersist
    public void prePersist() {
        if (this.hrVenda == null) {
            this.hrVenda = Instant.now();
        }

        if (this.dtVenda == null) {
            this.dtVenda = LocalDate.now();
        }
    }



}