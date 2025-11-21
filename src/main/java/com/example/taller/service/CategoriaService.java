package com.example.taller.service;

import com.example.taller.model.Categoria;
import com.example.taller.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository repo;

    public List<Categoria> listar() {
        return repo.findAll();
    }

    public Categoria guardar(Categoria c) {
        return repo.save(c);
    }

    public Categoria obtenerPorId(Integer id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Categoría no encontrada"));
    }

    public void eliminar(Integer id) {
        repo.deleteById(id);
    }
}