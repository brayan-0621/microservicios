package com.example.auth_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.auth_service.model.Usuario;
import com.example.auth_service.repository.UsuarioRepository;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository repo;

    @PostMapping("/register")
    public Usuario register(@RequestBody Usuario user) {
        return repo.save(user);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Usuario user) {
        Usuario u = repo.findByUsername(user.getUsername());

        if (u != null && u.getPassword().equals(user.getPassword())) {
            return u;
        }

        return null;
    }
}