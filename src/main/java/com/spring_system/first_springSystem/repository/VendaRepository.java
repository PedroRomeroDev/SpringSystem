package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.Venda;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VendaRepository extends JpaRepository <Venda, Integer> {}
