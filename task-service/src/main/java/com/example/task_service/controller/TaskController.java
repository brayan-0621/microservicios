package com.example.task_service.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.task_service.model.Tarea;
import com.example.task_service.service.TareaService;

import java.util.List;

@RestController
@RequestMapping("/tasks")
public class TaskController {

    @Autowired
    private TareaService service;

    @GetMapping("/{userId}")
    public List<Tarea> listar(@PathVariable Long userId) {
        return service.listarPorUsuarioId(userId);
    }

    @PostMapping
    public Tarea crear(@RequestBody Tarea tarea) {
        return service.guardar(tarea);
    }

    @PutMapping("/{id}")
    public void toggle(@PathVariable Long id) {
        service.toggle(id);
    }
}