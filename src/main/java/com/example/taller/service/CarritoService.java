package com.example.taller.service;

import com.example.taller.model.*;
import com.example.taller.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CarritoService {

    @Autowired private CarritoRepository carritoRepo;
    @Autowired private ProductoRepository productoRepo;

    public CarritoDeCompras obtenerOCrearCarrito(Usuario usuario) {
        CarritoDeCompras c = carritoRepo.findByUsuario(usuario);
        if (c == null) {
            c = new CarritoDeCompras();
            c.setUsuario(usuario);
            carritoRepo.save(c);
        }
        return c;
    }

    @Transactional
    public CarritoDeCompras agregarProducto(Usuario usuario, Long productoId, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser mayor a 0");

        Producto prod = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no existe: " + productoId));

        if (prod.getStock() < cantidad) throw new RuntimeException("Stock insuficiente para: " + prod.getNombre());

        // descontar stock
        prod.setStock(prod.getStock() - cantidad);
        productoRepo.save(prod);

        // obtener o crear carrito del usuario
        CarritoDeCompras carrito = obtenerOCrearCarrito(usuario);

        // agregar la referencia producto 'cantidad' veces (compatibilidad con tu ManyToMany actual)
        for (int i = 0; i < cantidad; i++) {
            carrito.getProductos().add(prod);
        }

        recalcularTotales(carrito);
        return carritoRepo.save(carrito);
    }

    @Transactional
    public CarritoDeCompras quitarProducto(Usuario usuario, Long productoId, int cantidad) {
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad debe ser mayor a 0");

        CarritoDeCompras carrito = carritoRepo.findByUsuario(usuario);
        if (carrito == null) throw new RuntimeException("Carrito no encontrado");

        Producto prod = productoRepo.findById(productoId)
                .orElseThrow(() -> new RuntimeException("Producto no existe: " + productoId));

        // contar cuántas instancias del producto hay en el carrito
        int presentes = (int) carrito.getProductos().stream().filter(p -> p.getIdProducto().equals(productoId)).count();
        if (presentes == 0) throw new RuntimeException("Producto no está en el carrito");

        int toRemove = Math.min(presentes, cantidad);
        // eliminar 'toRemove' instancias (iterando para eliminar)
        for (int r = 0; r < toRemove; r++) {
            carrito.getProductos().removeIf(p -> p.getIdProducto().equals(productoId));
        }

        // devolver stock al producto
        prod.setStock(prod.getStock() + toRemove);
        productoRepo.save(prod);

        recalcularTotales(carrito);
        return carritoRepo.save(carrito);
    }

    @Transactional
    public CarritoDeCompras vaciarCarrito(Usuario usuario) {
        CarritoDeCompras carrito = carritoRepo.findByUsuario(usuario);
        if (carrito == null) throw new RuntimeException("Carrito no encontrado");

        // devolver stock de todos los productos contenidos
        carrito.getProductos().forEach(p -> {
            Producto prod = productoRepo.findById(p.getIdProducto()).orElse(null);
            if (prod != null) {
                prod.setStock(prod.getStock() + 1);
                productoRepo.save(prod);
            }
        });

        carrito.getProductos().clear();
        carrito.setSubtotal(0);
        carrito.setImpuestos(0);
        return carritoRepo.save(carrito);
    }

    private void recalcularTotales(CarritoDeCompras carrito) {
        double subtotal = carrito.getProductos().stream()
                .mapToDouble(Producto::getPrecio)
                .sum();
        carrito.setSubtotal(subtotal);
        carrito.setImpuestos(Math.round(subtotal * 0.19 * 100.0) / 100.0); // redondea a 2 decimales
    }
}
