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
@Table(name = "categoria")
public class Categoria {
    @Id
    @Column(name = "cd_categoria", nullable = false)
    private Integer id;

    @Column(name = "nm_categoria", length = 100)
    private String nmCategoria;


}