package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.VendaProduto;
import com.spring_system.first_springSystem.model.VendaProdutoId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaProdutoRepository extends JpaRepository <VendaProduto, VendaProdutoId>{}
