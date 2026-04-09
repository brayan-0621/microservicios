package com.example.task_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.task_service.model.Tarea;

import java.util.List;

public interface TareaRepository extends JpaRepository<Tarea, Long> {
    List<Tarea> findByUsuarioId(Long usuarioId);
}