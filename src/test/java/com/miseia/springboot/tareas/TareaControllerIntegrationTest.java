package com.miseia.springboot.tareas;

import com.miseia.springboot.tareas.entity.Tarea;
import com.miseia.springboot.tareas.repository.TareaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.time.LocalDate;

import static org.hamcrest.Matchers.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TareaControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private TareaRepository tareaRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        tareaRepository.deleteAll();
    }

    @Test
    void testCrearTarea() throws Exception {
        Tarea nuevaTarea = new Tarea("Comprar leche", "Ir al supermercado", LocalDate.now().plusDays(1));

        mockMvc.perform(post("/api/tareas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(nuevaTarea)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id", notNullValue()))
                .andExpect(jsonPath("$.titulo", is("Comprar leche")))
                .andExpect(jsonPath("$.descripcion", is("Ir al supermercado")))
                .andExpect(jsonPath("$.completada", is(false)));
    }

    @Test
    void testObtenerTodas() throws Exception {
        tareaRepository.save(new Tarea("Tarea 1", "Descripción 1"));
        tareaRepository.save(new Tarea("Tarea 2", "Descripción 2"));

        mockMvc.perform(get("/api/tareas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].titulo", is("Tarea 1")))
                .andExpect(jsonPath("$[1].titulo", is("Tarea 2")));
    }

    @Test
    void testObtenerPorId() throws Exception {
        Tarea tarea = tareaRepository.save(new Tarea("Tarea para obtener", "Descripción"));

        mockMvc.perform(get("/api/tareas/" + tarea.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(tarea.getId().intValue())))
                .andExpect(jsonPath("$.titulo", is("Tarea para obtener")));
    }

    @Test
    void testObtenerPorIdNoExistente() throws Exception {
        mockMvc.perform(get("/api/tareas/999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void testActualizarTarea() throws Exception {
        Tarea tareaOriginal = tareaRepository.save(new Tarea("Tarea original", "Descripción original"));

        Tarea tareaActualizada = new Tarea("Tarea actualizada", "Nueva descripción");
        tareaActualizada.setCompletada(true);

        mockMvc.perform(put("/api/tareas/" + tareaOriginal.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tareaActualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo", is("Tarea actualizada")))
                .andExpect(jsonPath("$.descripcion", is("Nueva descripción")))
                .andExpect(jsonPath("$.completada", is(true)));
    }

    @Test
    void testActualizarTareaNoExistente() throws Exception {
        Tarea tarea = new Tarea("Tarea", "Descripción");

        mockMvc.perform(put("/api/tareas/999")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tarea)))
                .andExpect(status().isNotFound());
    }

    @Test
    void testEliminarTarea() throws Exception {
        Tarea tarea = tareaRepository.save(new Tarea("Tarea a eliminar", "Descripción"));

        mockMvc.perform(delete("/api/tareas/" + tarea.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/tareas/" + tarea.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void testObtenerCompletadas() throws Exception {
        Tarea tareaCompletada = new Tarea("Tarea completada", "Descripción");
        tareaCompletada.setCompletada(true);
        tareaRepository.save(tareaCompletada);

        Tarea tareaPendiente = new Tarea("Tarea pendiente", "Descripción");
        tareaRepository.save(tareaPendiente);

        mockMvc.perform(get("/api/tareas/completadas/listar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].titulo", is("Tarea completada")));
    }

    @Test
    void testObtenerPendientes() throws Exception {
        Tarea tareaCompletada = new Tarea("Tarea completada", "Descripción");
        tareaCompletada.setCompletada(true);
        tareaRepository.save(tareaCompletada);

        Tarea tareaPendiente = new Tarea("Tarea pendiente", "Descripción");
        tareaRepository.save(tareaPendiente);

        mockMvc.perform(get("/api/tareas/pendientes/listar"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].titulo", is("Tarea pendiente")));
    }

    @Test
    void testActualizarFechaVencimiento() throws Exception {
        Tarea tarea = tareaRepository.save(new Tarea("Tarea", "Descripción", LocalDate.now()));

        Tarea tareaActualizada = new Tarea("Tarea", "Descripción", LocalDate.now().plusDays(5));

        mockMvc.perform(put("/api/tareas/" + tarea.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tareaActualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.fechaVencimiento", notNullValue()));
    }

    @Test
    void testFlujoCrudCompleto() throws Exception {
        Tarea nuevaTarea = new Tarea("Tarea de flujo completo", "Descripción del flujo", LocalDate.now().plusDays(2));
        MvcResult createResult = mockMvc.perform(post("/api/tareas")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(nuevaTarea)))
                .andExpect(status().isCreated())
                .andReturn();

        String responseBody = createResult.getResponse().getContentAsString();
        Tarea tareaCreada = objectMapper.readValue(responseBody, Tarea.class);

        mockMvc.perform(get("/api/tareas/" + tareaCreada.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo", is("Tarea de flujo completo")));

        Tarea tareaActualizada = new Tarea("Tarea actualizada", "Descripción actualizada");
        tareaActualizada.setCompletada(true);
        mockMvc.perform(put("/api/tareas/" + tareaCreada.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(tareaActualizada)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.completada", is(true)));

        mockMvc.perform(delete("/api/tareas/" + tareaCreada.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/tareas/" + tareaCreada.getId()))
                .andExpect(status().isNotFound());
    }
}
