package com.example.task_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.task_service.model.Tarea;
import com.example.task_service.repository.TareaRepository;

import java.util.List;

@Service
public class TareaService {

    @Autowired
    private TareaRepository repo;

    public List<Tarea> listarPorUsuarioId(Long userId) {
        return repo.findByUsuarioId(userId);
    }

    public Tarea guardar(Tarea tarea) {
        return repo.save(tarea);
    }

    public void toggle(Long id) {
        Tarea t = repo.findById(id).orElse(null);
        if (t != null) {
            t.setCompletado(!t.isCompletado());
            repo.save(t);
        }
    }
}