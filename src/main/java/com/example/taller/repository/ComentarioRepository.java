package com.example.taller.repository;

import com.example.taller.model.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface ComentarioRepository extends JpaRepository<Comentario, Long> {
    List<Comentario> findByFechaGreaterThanEqual(LocalDate fecha);
    List<Comentario> findByFecha(LocalDate fecha);
}
