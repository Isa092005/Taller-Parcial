package com.example.taller.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.taller.model.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}