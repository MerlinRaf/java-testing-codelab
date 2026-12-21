package com.codelab.controller;

import com.codelab.service.ContactService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ContactController.class)
class ContactControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ContactService contactService;

    @Test
    @DisplayName("GET /contacto muestra el formulario")
    void getContacto_muestraFormulario() throws Exception {
        mockMvc.perform(get("/contacto"))
                .andExpect(status().isOk())
                .andExpect(view().name("contacto"))
                .andExpect(model().attributeExists("contactForm"));
    }

    @Test
    @DisplayName("POST /contacto con datos válidos redirige con éxito y llama al servicio")
    void postContacto_valido_redirige() throws Exception {
        mockMvc.perform(post("/contacto")
                        .param("nombre", "Ana")
                        .param("correo", "ana@correo.com")
                        .param("mensaje", "Hola quiero información del curso"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contacto#form-contacto"))
                .andExpect(flash().attributeExists("contactSuccess"));

        verify(contactService).validateAndAccept(any());
    }

    @Test
    @DisplayName("POST /contacto con campos vacíos devuelve errores de validación y no llama al servicio")
    void postContacto_invalido_muestraErrores() throws Exception {
        mockMvc.perform(post("/contacto")
                        .param("nombre", "")
                        .param("correo", "no-es-correo")
                        .param("mensaje", "corto"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/contacto#form-contacto"))
                .andExpect(flash().attributeExists("org.springframework.validation.BindingResult.contactForm"));

        verify(contactService, never()).validateAndAccept(any());
    }

    @Test
    @DisplayName("POST /contacto con correo vacío muestra error de validación")
    void postContacto_correoVacio_muestraError() throws Exception {
        mockMvc.perform(post("/contacto")
                        .param("nombre", "Ana")
                        .param("correo", "")
                        .param("mensaje", "Mensaje válido de prueba"))
                .andExpect(status().is3xxRedirection())
                .andExpect(flash().attributeExists("org.springframework.validation.BindingResult.contactForm"));

        verify(contactService, never()).validateAndAccept(any());
    }
}
