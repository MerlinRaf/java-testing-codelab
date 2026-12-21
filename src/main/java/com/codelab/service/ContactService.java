package com.codelab.service;

import com.codelab.model.ContactForm;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    public void validateAndAccept(ContactForm form) {
        // La validación la realiza Bean Validation en el controlador.
        // Este método existe como punto de extensión (persistencia/envío) para versiones futuras.
        if (form == null) {
            throw new IllegalArgumentException("El formulario es requerido.");
        }
    }
}
