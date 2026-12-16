package com.example.gestorTareas.controller;

import com.example.gestorTareas.client.TareasClient;
import com.example.gestorTareas.model.GestorTareas;
import com.example.gestorTareas.model.GestorTareasDTO;
import com.example.gestorTareas.model.TareasDTO;
import com.example.gestorTareas.repository.GestorTareasRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios/{usuario}/tareas")
public class GestorTareasController {

    private final TareasClient client;
    private final GestorTareasRepository repository;

    public GestorTareasController(TareasClient client, GestorTareasRepository repository) {
        this.client = client;
        this.repository = repository;
    }

    @GetMapping
    public GestorTareasDTO listar(@PathVariable String usuario) {
        List<TareasDTO> tareas = repository.findByUsuario(usuario).stream()
                .map(fila -> client.obtener(fila.getTareaId()))
                .toList();
        return new GestorTareasDTO(usuario, tareas);
    }

    @PostMapping("/{tareaId}")
    public void asignar(@PathVariable String usuario, @PathVariable Long tareaId) {
        repository.save(new GestorTareas(usuario, tareaId));
    }
}