package com.spring_system.first_springSystem.repository;

import com.spring_system.first_springSystem.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository <Cliente,Integer> {}
