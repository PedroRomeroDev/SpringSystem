package com.spring_system.first_springSystem.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "fornecedor")
public class Fornecedor {
    @Id
    @Column(name = "cd_fornecedor", nullable = false)
    private Integer id;

    @Column(name = "nm_fornecedor", length = 200)
    private String nmFornecedor;

    @Column(name = "cd_cnpj_fornecedor", length = 200)
    private String cdCnpjFornecedor;

    @Column(name = "cd_telefone_fornecedor", length = 15)
    private String cdTelefoneFornecedor;

    @Column(name = "ds_endereco_fornecedor", length = 200)
    private String dsEnderecoFornecedor;


}