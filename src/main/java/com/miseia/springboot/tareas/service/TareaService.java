package com.miseia.springboot.tareas.service;

import com.miseia.springboot.tareas.entity.Tarea;
import com.miseia.springboot.tareas.repository.TareaRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<Tarea> obtenerTodas() {
        return tareaRepository.findAll();
    }

    public Optional<Tarea> obtenerPorId(Long id) {
        return tareaRepository.findById(id);
    }

    public Tarea crear(Tarea tarea) {
        return tareaRepository.save(tarea);
    }

    public Tarea actualizar(Long id, Tarea tareaActualizada) {
        return tareaRepository.findById(id).map(tarea -> {
            tarea.setTitulo(tareaActualizada.getTitulo());
            tarea.setDescripcion(tareaActualizada.getDescripcion());
            tarea.setCompletada(tareaActualizada.getCompletada());
            tarea.setFechaVencimiento(tareaActualizada.getFechaVencimiento());
            return tareaRepository.save(tarea);
        }).orElseThrow(() -> new IllegalArgumentException("Tarea no encontrada"));
    }

    public void eliminar(Long id) {
        tareaRepository.deleteById(id);
    }

    public List<Tarea> obtenerCompletadas() {
        return tareaRepository.findByCompletada(true);
    }

    public List<Tarea> obtenerPendientes() {
        return tareaRepository.findByCompletada(false);
    }
}
