package com.example.taller.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.taller.model.OrdenDeCompra;
import com.example.taller.model.Producto;
import com.example.taller.repository.OrdenDeCompraRepository;
import com.example.taller.repository.ProductoRepository;

@Service
public class OrdenDeCompraService {

    @Autowired
    private OrdenDeCompraRepository repo;

    @Autowired
    private ProductoRepository productoRepo;

    public OrdenDeCompra crearOrden(List<Long> productosIds, double envio) {

        OrdenDeCompra orden = new OrdenDeCompra();

        double subtotal = 0;

        for (Long id : productosIds) {
            Producto p = productoRepo.findById(id)
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            orden.getProductos().add(p);
            subtotal += p.getPrecio();
        }

        double impuestos = subtotal * 0.19;
        double total = subtotal + impuestos + envio;

        orden.setSubtotal(subtotal);
        orden.setImpuestos(impuestos);
        orden.setEnvio(envio);
        orden.setTotal(total);

        return repo.save(orden);
    }

    public OrdenDeCompra obtenerPorId(Integer id) {
        return repo.findById(id).orElseThrow(() -> new RuntimeException("Orden no encontrada"));
    }

    public List<OrdenDeCompra> listar() {
        return repo.findAll();
    }
}