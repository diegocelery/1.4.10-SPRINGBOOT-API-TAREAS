package com.miseia.springboot.tareas;

import com.miseia.springboot.tareas.entity.Tarea;
import com.miseia.springboot.tareas.repository.TareaRepository;
import com.miseia.springboot.tareas.service.TareaService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TareaServiceIntegrationTest {

    @Autowired
    private TareaService tareaService;

    @Autowired
    private TareaRepository tareaRepository;

    @BeforeEach
    void setUp() {
        tareaRepository.deleteAll();
    }

    @Test
    void testCrearTarea() {
        Tarea tarea = new Tarea("Nueva tarea", "Descripción", LocalDate.now().plusDays(1));
        Tarea tareaCreada = tareaService.crear(tarea);

        assertNotNull(tareaCreada.getId());
        assertEquals("Nueva tarea", tareaCreada.getTitulo());
        assertEquals("Descripción", tareaCreada.getDescripcion());
        assertFalse(tareaCreada.getCompletada());
    }

    @Test
    void testObtenerTodas() {
        tareaService.crear(new Tarea("Tarea 1", "Desc 1"));
        tareaService.crear(new Tarea("Tarea 2", "Desc 2"));
        tareaService.crear(new Tarea("Tarea 3", "Desc 3"));

        List<Tarea> tareas = tareaService.obtenerTodas();

        assertEquals(3, tareas.size());
    }

    @Test
    void testObtenerPorId() {
        Tarea tareaCreada = tareaService.crear(new Tarea("Tarea a buscar", "Descripción"));
        Optional<Tarea> tareaEncontrada = tareaService.obtenerPorId(tareaCreada.getId());

        assertTrue(tareaEncontrada.isPresent());
        assertEquals("Tarea a buscar", tareaEncontrada.get().getTitulo());
    }

    @Test
    void testObtenerPorIdNoExistente() {
        Optional<Tarea> tarea = tareaService.obtenerPorId(999L);

        assertFalse(tarea.isPresent());
    }

    @Test
    void testActualizarTarea() {
        Tarea tareaOriginal = tareaService.crear(new Tarea("Original", "Desc original"));

        Tarea tareaActualizada = new Tarea("Actualizada", "Desc actualizada");
        tareaActualizada.setCompletada(true);
        tareaActualizada.setFechaVencimiento(LocalDate.now().plusDays(3));

        Tarea resultado = tareaService.actualizar(tareaOriginal.getId(), tareaActualizada);

        assertEquals("Actualizada", resultado.getTitulo());
        assertEquals("Desc actualizada", resultado.getDescripcion());
        assertTrue(resultado.getCompletada());
        assertNotNull(resultado.getFechaVencimiento());
    }

    @Test
    void testActualizarTareaNoExistente() {
        Tarea tarea = new Tarea("Tarea", "Descripción");

        assertThrows(IllegalArgumentException.class, () -> tareaService.actualizar(999L, tarea));
    }

    @Test
    void testEliminarTarea() {
        Tarea tarea = tareaService.crear(new Tarea("Tarea a eliminar", "Descripción"));
        Long id = tarea.getId();

        tareaService.eliminar(id);

        Optional<Tarea> tareaEliminada = tareaService.obtenerPorId(id);
        assertFalse(tareaEliminada.isPresent());
    }

    @Test
    void testObtenerCompletadas() {
        Tarea completada1 = new Tarea("Completada 1", "Desc");
        completada1.setCompletada(true);
        tareaService.crear(completada1);

        Tarea completada2 = new Tarea("Completada 2", "Desc");
        completada2.setCompletada(true);
        tareaService.crear(completada2);

        Tarea pendiente = new Tarea("Pendiente", "Desc");
        tareaService.crear(pendiente);

        List<Tarea> completadas = tareaService.obtenerCompletadas();

        assertEquals(2, completadas.size());
        assertTrue(completadas.stream().allMatch(Tarea::getCompletada));
    }

    @Test
    void testObtenerPendientes() {
        Tarea completada = new Tarea("Completada", "Desc");
        completada.setCompletada(true);
        tareaService.crear(completada);

        Tarea pendiente1 = new Tarea("Pendiente 1", "Desc");
        tareaService.crear(pendiente1);

        Tarea pendiente2 = new Tarea("Pendiente 2", "Desc");
        tareaService.crear(pendiente2);

        List<Tarea> pendientes = tareaService.obtenerPendientes();

        assertEquals(2, pendientes.size());
        assertTrue(pendientes.stream().allMatch(t -> !t.getCompletada()));
    }

    @Test
    void testFechaVencimiento() {
        LocalDate fechaVencimiento = LocalDate.now().plusDays(5);
        Tarea tarea = new Tarea("Tarea con vencimiento", "Descripción", fechaVencimiento);
        Tarea tareaCreada = tareaService.crear(tarea);

        assertEquals(fechaVencimiento, tareaCreada.getFechaVencimiento());
    }

    @Test
    void testActualizarSoloTitulo() {
        Tarea original = tareaService.crear(new Tarea("Título original", "Descripción original"));

        Tarea actualizacion = new Tarea("Nuevo título", original.getDescripcion());
        actualizacion.setCompletada(original.getCompletada());
        actualizacion.setFechaVencimiento(original.getFechaVencimiento());

        Tarea resultado = tareaService.actualizar(original.getId(), actualizacion);

        assertEquals("Nuevo título", resultado.getTitulo());
        assertEquals("Descripción original", resultado.getDescripcion());
    }
}
