package com.codelab.service;

import com.codelab.model.Task;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    private TaskService service;

    @BeforeEach
    void setUp() {
        service = new TaskService();
    }

    @Test
    @DisplayName("Crear tarea válida la guarda como pendiente")
    void create_guardaTareaPendiente() {
        Task t = service.create("Aprender JUnit");
        assertNotNull(t);
        assertEquals("Aprender JUnit", t.getTitulo());
        assertFalse(t.isCompletada());
        assertEquals(1, service.findAll().size());
    }

    @Test
    @DisplayName("Crear tarea con espacios recorta el título")
    void create_recortaTitulo() {
        Task t = service.create("  Probar Mockito  ");
        assertEquals("Probar Mockito", t.getTitulo());
    }

    @Test
    @DisplayName("Crear tarea con título vacío lanza excepción")
    void create_tituloVacio_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.create("   "));
        assertEquals("El título de la tarea es obligatorio.", ex.getMessage());
        assertTrue(service.findAll().isEmpty());
    }

    @Test
    @DisplayName("Crear tarea con título nulo lanza excepción")
    void create_tituloNulo_lanzaExcepcion() {
        assertThrows(IllegalArgumentException.class, () -> service.create(null));
        assertTrue(service.findAll().isEmpty());
    }

    @Test
    @DisplayName("Toggle cambia el estado de completada")
    void toggle_cambiaEstado() {
        Task t = service.create("Probar toggle");
        service.toggle(t.getId());
        assertTrue(service.findAll().get(0).isCompletada());
        service.toggle(t.getId());
        assertFalse(service.findAll().get(0).isCompletada());
    }

    @Test
    @DisplayName("Toggle de tarea inexistente lanza excepción")
    void toggle_inexistente_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.toggle(999));
        assertEquals("Tarea no encontrada.", ex.getMessage());
    }

    @Test
    @DisplayName("Eliminar tarea existente la quita de la lista")
    void delete_existente_elimina() {
        Task t = service.create("Borrar");
        service.delete(t.getId());
        assertTrue(service.findAll().isEmpty());
    }

    @Test
    @DisplayName("Eliminar tarea inexistente lanza excepción")
    void delete_inexistente_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.delete(123));
        assertEquals("Tarea no encontrada.", ex.getMessage());
    }
}
