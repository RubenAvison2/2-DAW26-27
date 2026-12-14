package com.example.videoclub.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


import java.util.List;

@Entity
public class Videoclub {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String IdUsuario;

    private List<String> IdSeries;

    public Videoclub() {
    }

    public Videoclub(String IdUsuario, List<String> IdSeries) {
        this.IdUsuario = IdUsuario;
        this.IdSeries = IdSeries;
    }
}