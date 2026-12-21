package com.codelab.service;

import com.codelab.model.ContactForm;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ContactServiceTest {

    private final ContactService service = new ContactService();

    @Test
    @DisplayName("Acepta un formulario válido (no lanza excepción)")
    void validateAndAccept_formularioValido_noLanzaExcepcion() {
        ContactForm form = new ContactForm();
        form.setNombre("Ana");
        form.setCorreo("ana@correo.com");
        form.setMensaje("Hola, quiero información.");
        assertDoesNotThrow(() -> service.validateAndAccept(form));
    }

    @Test
    @DisplayName("Formulario nulo lanza excepción")
    void validateAndAccept_nulo_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.validateAndAccept(null));
        assertEquals("El formulario es requerido.", ex.getMessage());
    }
}
