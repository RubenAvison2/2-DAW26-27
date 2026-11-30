package com.example.demo.service;


import com.example.demo.model.Tarea;
import com.example.demo.repository.TareaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> listarTodas() {
        return tareaRepository.findAll();
    }

    public Optional<Tarea> buscarPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea crear(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    public Optional<Tarea> marcarCompletada(Long id, boolean completada) {
        return tareaRepository.findById(id).map(tarea -> {
            tarea.setCompletada(completada);
            return tareaRepository.save(tarea);
        });
    }

    public boolean eliminar(Long id) {
        if (!tareaRepository.existsById(id)) {
            return false;
        }
        tareaRepository.deleteById(id);
        return true;
    }
}