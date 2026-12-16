package com.example.gestorTareas.model;

import java.util.List;

public record GestorTareasDTO(String usuario, List<TareasDTO> tareas) {}