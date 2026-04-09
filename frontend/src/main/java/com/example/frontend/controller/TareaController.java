package com.example.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import com.example.frontend.model.Tarea;
import com.example.frontend.model.Usuario;

import jakarta.servlet.http.HttpSession;

import java.util.Arrays;
import java.util.List;

@Controller
public class TareaController {

    private final String TASK_URL = "http://task-service:8080/tasks";

    @GetMapping("/tareas")
    public String tareas(HttpSession session, Model model) {

        Usuario user = (Usuario) session.getAttribute("usuario");
        if (user == null)
            return "redirect:/login";

        RestTemplate rest = new RestTemplate();

        Tarea[] tareasArray = rest.getForObject(
                TASK_URL + "/" + user.getId(),
                Tarea[].class);

        List<Tarea> tareas = Arrays.asList(tareasArray);

        model.addAttribute("tareas", tareas);

        return "tareas";
    }

    @PostMapping("/tareas")
    public String crear(@RequestParam String titulo, HttpSession session) {

        Usuario user = (Usuario) session.getAttribute("usuario");

        Tarea t = new Tarea();
        t.setTitulo(titulo);
        t.setCompletado(false);
        t.setUsuarioId(user.getId());

        RestTemplate rest = new RestTemplate();
        rest.postForObject(TASK_URL, t, Tarea.class);

        return "redirect:/tareas";
    }

    @PostMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {

        RestTemplate rest = new RestTemplate();
        rest.put(TASK_URL + "/" + id, null);

        return "redirect:/tareas";
    }
}