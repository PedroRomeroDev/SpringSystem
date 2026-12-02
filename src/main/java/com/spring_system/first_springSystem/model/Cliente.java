package com.spring_system.first_springSystem.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "cliente", uniqueConstraints = {@UniqueConstraint(name = "cd_cpf_cnpj_cliente",
        columnNames = {"cd_cpf_cnpj_cliente"})})
public class Cliente {
    @Id
    @Column(name = "cd_cliente", nullable = false)
    private Integer id;

    @Column(name = "nm_cliente", length = 200)
    private String nmCliente;

    @Column(name = "ds_tipo_cliente", length = 2)
    private String dsTipoCliente;

    @Column(name = "cd_cpf_cnpj_cliente", length = 14)
    private String cdCpfCnpjCliente;

    @Column(name = "cd_telefone_cliente", length = 15)
    private String cdTelefoneCliente;


}