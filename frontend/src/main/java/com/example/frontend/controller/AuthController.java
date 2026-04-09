package com.example.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.example.frontend.model.Usuario;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    private final String AUTH_URL = "http://auth-service:8080/auth";

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @PostMapping("/login")
    public String login(Usuario user, HttpSession session) {

        RestTemplate rest = new RestTemplate();

        Usuario response = rest.postForObject(
                AUTH_URL + "/login",
                user,
                Usuario.class);

        if (response != null) {
            session.setAttribute("usuario", response);
            return "redirect:/tareas";
        }

        return "login";
    }

    @GetMapping("/registro")
    public String registroForm() {
        return "registro";
    }

    @PostMapping("/registro")
    public String registro(Usuario user) {

        RestTemplate rest = new RestTemplate();

        rest.postForObject(
                AUTH_URL + "/register",
                user,
                Usuario.class);

        return "redirect:/login";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}