package com.example.gestorTareas.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import java.util.List;

@Entity
public class GestorTareas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String usuario;

    private Long IdTareas;

    public GestorTareas() {
    }

    public GestorTareas(String usuario, Long IdTareas) {
        this.usuario = usuario;
        this.IdTareas = IdTareas;
    }
    public Long getTareaId() {
        return IdTareas;
    }
}