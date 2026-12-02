package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository <Produto, Integer> {}
