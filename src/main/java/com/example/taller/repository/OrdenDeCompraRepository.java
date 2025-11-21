package com.example.taller.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taller.model.OrdenDeCompra;

public interface OrdenDeCompraRepository extends JpaRepository<OrdenDeCompra, Integer> {
}