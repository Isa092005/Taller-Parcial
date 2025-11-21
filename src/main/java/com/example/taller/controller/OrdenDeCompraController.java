package com.example.taller.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.taller.model.OrdenDeCompra;
import com.example.taller.service.OrdenDeCompraService;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenDeCompraController {

    @Autowired
    private OrdenDeCompraService service;

    @PostMapping
    public OrdenDeCompra crear(@RequestBody Map<String, Object> body) {

        List<Integer> productosIds = (List<Integer>) body.get("productos");
        double envio = Double.parseDouble(body.get("envio").toString());

        List<Long> ids = productosIds.stream().map(Long::valueOf).toList();

        return service.crearOrden(ids, envio);
    }

    @GetMapping("/{id}")
    public OrdenDeCompra obtener(@PathVariable Integer id) {
        return service.obtenerPorId(id);
    }

    @GetMapping
    public List<OrdenDeCompra> listar() {
        return service.listar();
    }
}