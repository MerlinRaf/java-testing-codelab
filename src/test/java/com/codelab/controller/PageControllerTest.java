package com.codelab.controller;

import com.codelab.service.CourseService;
import com.codelab.service.TaskService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(HomeController.class)
class PageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CourseService courseService;

    @MockitoBean
    private TaskService taskService;

    @Test
    @DisplayName("GET / devuelve la portada")
    void home_ok() throws Exception {
        when(courseService.findAll()).thenReturn(List.of());
        when(taskService.findAll()).thenReturn(List.of());
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(view().name("index"));
    }

    @Test
    @DisplayName("GET /cursos devuelve el catálogo")
    void cursos_ok() throws Exception {
        when(courseService.search(null, null)).thenReturn(List.of());
        when(courseService.niveles()).thenReturn(List.of("Inicial", "Intermedio"));
        mockMvc.perform(get("/cursos"))
                .andExpect(status().isOk())
                .andExpect(view().name("cursos"))
                .andExpect(model().attributeExists("courses", "niveles"));
    }

    @Test
    @DisplayName("GET /ruta devuelve la página de ruta")
    void ruta_ok() throws Exception {
        mockMvc.perform(get("/ruta"))
                .andExpect(status().isOk())
                .andExpect(view().name("ruta"));
    }

    @Test
    @DisplayName("GET /acerca devuelve la página acerca")
    void acerca_ok() throws Exception {
        mockMvc.perform(get("/acerca"))
                .andExpect(status().isOk())
                .andExpect(view().name("acerca"));
    }

    @Test
    @DisplayName("GET /cursos/{slug} existente muestra el detalle")
    void cursoDetalle_ok() throws Exception {
        when(courseService.findBySlug("java-desde-cero")).thenReturn(Optional.of(
                new com.codelab.model.Course("java-desde-cero", "Java desde cero", "Inicial", "desc", "Ana", "6 semanas", "S/ 0", List.of("Tema 1"))
        ));
        mockMvc.perform(get("/cursos/java-desde-cero"))
                .andExpect(status().isOk())
                .andExpect(view().name("curso-detalle"))
                .andExpect(model().attributeExists("course"));
    }

    @Test
    @DisplayName("GET /cursos/{slug} inexistente responde 404")
    void cursoDetalle_noExiste_404() throws Exception {
        when(courseService.findBySlug("nope")).thenReturn(Optional.empty());
        mockMvc.perform(get("/cursos/nope"))
                .andExpect(status().isNotFound());
    }
}
