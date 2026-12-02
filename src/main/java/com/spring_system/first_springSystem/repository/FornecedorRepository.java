package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.Fornecedor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FornecedorRepository extends JpaRepository <Fornecedor, Integer> {}
