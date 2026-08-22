package com.baozistore.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.baozistore.modeI.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}