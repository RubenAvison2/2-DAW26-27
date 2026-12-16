package com.example.gestorTareas.repository;

import com.example.gestorTareas.model.GestorTareas;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface GestorTareasRepository extends JpaRepository<GestorTareas, Long> {
    List<GestorTareas> findByUsuario(String usuario);
}