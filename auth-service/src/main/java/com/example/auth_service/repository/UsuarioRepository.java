package com.example.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.auth_service.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Usuario findByUsername(String username);
}