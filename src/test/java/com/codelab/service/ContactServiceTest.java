package com.codelab.service;

import com.codelab.model.ContactForm;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ContactServiceTest {

    @Mock
    private ContactRepository contactRepository;

    @InjectMocks
    private ContactService service;

    @Test
    @DisplayName("Acepta un formulario válido y lo guarda en el repositorio")
    void validateAndAccept_formularioValido_guarda() {
        ContactForm form = new ContactForm();
        form.setNombre("Ana");
        form.setCorreo("ana@correo.com");
        form.setMensaje("Hola, quiero información.");
        assertDoesNotThrow(() -> service.validateAndAccept(form));
        verify(contactRepository).save(form);
    }

    @Test
    @DisplayName("Formulario nulo lanza excepción y no guarda")
    void validateAndAccept_nulo_lanzaExcepcion() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> service.validateAndAccept(null));
        assertEquals("El formulario es requerido.", ex.getMessage());
        verify(contactRepository, never()).save(any());
    }
}
