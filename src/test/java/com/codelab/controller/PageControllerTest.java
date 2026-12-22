package com.codelab.controller;

import com.codelab.service.ContactService;
import com.codelab.service.CourseService;
import com.codelab.service.TaskService;
import jakarta.servlet.RequestDispatcher;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.containsString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest({HomeController.class, ContactController.class, CustomErrorController.class})
class PageControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CourseService courseService;

    @MockitoBean
    private TaskService taskService;

    @MockitoBean
    private ContactService contactService;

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
                .andExpect(model().attributeExists("course"))
                .andExpect(content().string(containsString("id=\"course-title\"")))
                .andExpect(content().string(containsString("id=\"course-syllabus\"")))
                .andExpect(content().string(containsString("id=\"btn-inscribirme\"")))
                .andExpect(content().string(containsString("id=\"btn-compartir\"")))
                .andExpect(content().string(containsString("\"@type\": \"Course\"")))
                .andExpect(content().string(containsString("\"@type\": \"BreadcrumbList\"")));
    }

    @Test
    @DisplayName("GET /cursos/{slug} inexistente responde 404")
    void cursoDetalle_noExiste_404() throws Exception {
        when(courseService.findBySlug("nope")).thenReturn(Optional.empty());
        mockMvc.perform(get("/cursos/nope"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("Portada incluye tira de calidad y metadatos sociales")
    void home_tiraCalidadYMetadatos() throws Exception {
        when(courseService.findAll()).thenReturn(List.of());
        when(taskService.findAll()).thenReturn(List.of());
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("id=\"quality-strip\"")))
                .andExpect(content().string(containsString("property=\"og:title\"")))
                .andExpect(content().string(containsString("name=\"twitter:card\"")))
                .andExpect(content().string(containsString("estilos.css?v=16")));
    }

    @Test
    @DisplayName("Contacto incluye preguntas frecuentes y JSON-LD FAQPage")
    void contacto_faqYJsonLd() throws Exception {
        mockMvc.perform(get("/contacto"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("id=\"faq\"")))
                .andExpect(content().string(containsString("\"@type\": \"FAQPage\"")));
    }

    @Test
    @DisplayName("Pie incluye enlace a GitHub con aviso de pestaña nueva")
    void home_enlaceGithubPestanaNueva() throws Exception {
        when(courseService.findAll()).thenReturn(List.of());
        when(taskService.findAll()).thenReturn(List.of());
        mockMvc.perform(get("/"))
                .andExpect(status().isOk())
                .andExpect(content().string(containsString("https://github.com/MerlinRaf/java-testing-codelab")))
                .andExpect(content().string(containsString("target=\"_blank\"")))
                .andExpect(content().string(containsString("rel=\"noopener noreferrer\"")))
                .andExpect(content().string(containsString("se abre en una pestaña nueva")));
    }

    @Test
    @DisplayName("Error 500 muestra página amigable con noindex")
    void error500_paginaAmigable() throws Exception {
        mockMvc.perform(get("/error").requestAttr(RequestDispatcher.ERROR_STATUS_CODE, 500))
                .andExpect(status().isOk())
                .andExpect(view().name("error/500"))
                .andExpect(content().string(containsString("noindex,nofollow")));
    }
}
