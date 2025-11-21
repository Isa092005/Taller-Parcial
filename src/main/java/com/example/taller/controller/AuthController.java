package com.example.taller.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.taller.config.JwtUtil;
import com.example.taller.model.Usuario;
import com.example.taller.repository.UsuarioRepository;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired private UsuarioRepository usuarioRepo;
    @Autowired private BCryptPasswordEncoder encoder;
    @Autowired private AuthenticationManager authManager;
    @Autowired private JwtUtil jwtUtil;

    @PostMapping("/register")
    public Map<String,Object> register(@RequestBody Usuario u){
        if(usuarioRepo.existsByCorreoElectronico(u.getCorreoElectronico()))
            throw new RuntimeException("Correo ya registrado");

        u.setContraseña(encoder.encode(u.getContraseña()));
        usuarioRepo.save(u);

        return Map.of("msg","Usuario creado");
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody Map<String,String> body){
        String correo = body.get("correoElectronico");
        String pass = body.get("contraseña");

        Authentication auth = authManager.authenticate(
            new UsernamePasswordAuthenticationToken(correo, pass)
        );

        String token = jwtUtil.generateToken(correo);

        return Map.of("token", token);
    }
}
