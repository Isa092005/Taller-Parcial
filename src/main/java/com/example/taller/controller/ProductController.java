package com.example.taller.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.taller.model.Producto;
import com.example.taller.repository.ProductoRepository;

@RestController
@RequestMapping("/api/productos")
public class ProductController {

  @Autowired private ProductoRepository repo;

  @GetMapping
  public List<Producto> listar(@RequestParam(defaultValue = "15") int stockMax){
    return repo.findByStockLessThanEqual(stockMax);
  }

  @GetMapping("/all")
  public List<Producto> listarTodos(){
    return repo.findAll();
  }

  @GetMapping("/{id}")
  public Producto obtenerPorId(@PathVariable Long id){
    return repo.findById(id)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
  }
}
