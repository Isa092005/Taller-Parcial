package com.example.taller.repository;

import com.example.taller.model.CarritoDeCompras;
import com.example.taller.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarritoRepository extends JpaRepository<CarritoDeCompras, Long> {
    CarritoDeCompras findByUsuario(Usuario usuario);
}
