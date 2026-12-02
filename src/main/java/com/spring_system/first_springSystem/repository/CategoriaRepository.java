package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository <Categoria, Integer> {}
