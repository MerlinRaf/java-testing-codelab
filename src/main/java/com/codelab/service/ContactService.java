package com.codelab.service;

import com.codelab.model.ContactForm;
import org.springframework.stereotype.Service;

@Service
public class ContactService {
    private final ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public void validateAndAccept(ContactForm form) {
        // La validación de campos la realiza Bean Validation en el controlador.
        if (form == null) {
            throw new IllegalArgumentException("El formulario es requerido.");
        }
        contactRepository.save(form);
    }
}
