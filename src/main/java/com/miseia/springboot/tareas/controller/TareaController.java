package com.miseia.springboot.tareas.controller;

import com.miseia.springboot.tareas.entity.Tarea;
import com.miseia.springboot.tareas.service.TareaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
@Tag(name = "Tareas", description = "Operaciones CRUD para gestionar tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    @Operation(summary = "Obtener todas las tareas", description = "Retorna una lista de todas las tareas")
    @ApiResponse(responseCode = "200", description = "Lista de tareas obtenida exitosamente")
    public ResponseEntity<List<Tarea>> obtenerTodas() {
        return ResponseEntity.ok(tareaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener tarea por ID", description = "Retorna una tarea específica por su ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea encontrada"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    })
    public ResponseEntity<Tarea> obtenerPorId(@PathVariable Long id) {
        return tareaService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @Operation(summary = "Crear nueva tarea", description = "Crea una nueva tarea en la base de datos")
    @ApiResponse(responseCode = "201", description = "Tarea creada exitosamente")
    public ResponseEntity<Tarea> crear(@RequestBody Tarea tarea) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tareaService.crear(tarea));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar tarea", description = "Actualiza una tarea existente")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tarea actualizada exitosamente"),
            @ApiResponse(responseCode = "404", description = "Tarea no encontrada")
    })
    public ResponseEntity<Tarea> actualizar(@PathVariable Long id, @RequestBody Tarea tarea) {
        try {
            return ResponseEntity.ok(tareaService.actualizar(id, tarea));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar tarea", description = "Elimina una tarea de la base de datos")
    @ApiResponse(responseCode = "204", description = "Tarea eliminada exitosamente")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/completadas/listar")
    @Operation(summary = "Obtener tareas completadas", description = "Retorna todas las tareas con estado completado")
    @ApiResponse(responseCode = "200", description = "Lista de tareas completadas obtenida exitosamente")
    public ResponseEntity<List<Tarea>> obtenerCompletadas() {
        return ResponseEntity.ok(tareaService.obtenerCompletadas());
    }

    @GetMapping("/pendientes/listar")
    @Operation(summary = "Obtener tareas pendientes", description = "Retorna todas las tareas con estado pendiente")
    @ApiResponse(responseCode = "200", description = "Lista de tareas pendientes obtenida exitosamente")
    public ResponseEntity<List<Tarea>> obtenerPendientes() {
        return ResponseEntity.ok(tareaService.obtenerPendientes());
    }
}
