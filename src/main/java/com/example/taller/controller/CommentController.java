package com.example.taller.controller;

import com.example.taller.model.Comentario;
import com.example.taller.repository.ComentarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/comentarios")
public class CommentController {

    @Autowired
    private ComentarioRepository repo;

    @GetMapping("/desde")
    public List<Comentario> listarDesde(
            @RequestParam("fecha")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha
    ) {
        return repo.findByFechaGreaterThanEqual(fecha);
    }

    @GetMapping("/por-fecha")
    public List<Comentario> listarPorFecha(
            @RequestParam("fecha")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate fecha
    ) {
        return repo.findByFecha(fecha);
    }
}
