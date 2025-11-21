package com.example.taller.controller;

import com.example.taller.model.*;
import com.example.taller.repository.*;
import com.example.taller.service.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/carrito")
public class CartController {

    @Autowired private CarritoRepository carritoRepo;
    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private ProductoRepository productoRepo;
    @Autowired private CarritoService carritoService;

    @PostMapping("/crear")
    public CarritoDeCompras crearCarrito(@AuthenticationPrincipal UserDetails userDetails) {
        String correo = userDetails.getUsername();
        Usuario u = usuarioRepo.findByCorreoElectronico(correo).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        return carritoService.obtenerOCrearCarrito(u);
    }

    @PostMapping("/agregar")
public CarritoDeCompras agregarProducto(
        @AuthenticationPrincipal UserDetails userDetails,
        @RequestBody Map<String, Object> body
) {
    String correo = userDetails.getUsername();
    Usuario usuario = usuarioRepo.findByCorreoElectronico(correo)
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

    Long idProducto = Long.valueOf(body.get("idProducto").toString());
    Integer cantidad = Integer.valueOf(body.get("cantidad").toString());
    CarritoDeCompras carrito = carritoRepo.findByUsuario(usuario);

    if (carrito == null) {
        carrito = new CarritoDeCompras();
        carrito.setUsuario(usuario);
        carrito.setSubtotal(0.0);
        carrito.setImpuestos(0.0);
        carrito = carritoRepo.save(carrito);
    }


    Producto producto = productoRepo.findById(idProducto)
            .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

    if (producto.getStock() < cantidad) {
        throw new RuntimeException("No hay suficiente stock de: " + producto.getNombre());
    }

    producto.setStock(producto.getStock() - cantidad);
    productoRepo.save(producto);

    for (int i = 0; i < cantidad; i++) {
        carrito.getProductos().add(producto);
    }

    double subtotal = carrito.getProductos().stream()
            .mapToDouble(Producto::getPrecio)
            .sum();

    carrito.setSubtotal(subtotal);
    carrito.setImpuestos(subtotal * 0.19);

    return carritoRepo.save(carrito);
}

@GetMapping("/{idCarrito}")
    public CarritoDeCompras verCarrito(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long idCarrito) {

        CarritoDeCompras carrito = carritoRepo.findById(idCarrito)
                .orElseThrow(() -> new RuntimeException("Carrito no encontrado"));

        String correo = userDetails.getUsername();
        Usuario usuario = usuarioRepo.findByCorreoElectronico(correo)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!carrito.getUsuario().getIdUsuario().equals(usuario.getIdUsuario())) {
            throw new RuntimeException("No autorizado: este carrito no te pertenece");
        }

        return carrito;
    }

}
