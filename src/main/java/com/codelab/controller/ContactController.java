package com.codelab.controller;

import com.codelab.model.ContactForm;
import com.codelab.service.ContactService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ContactController {
    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping("/contacto")
    public String contacto(Model model) {
        if (!model.containsAttribute("contactForm")) {
            model.addAttribute("contactForm", new ContactForm());
        }
        return "contacto";
    }

    @PostMapping("/contacto")
    public String enviar(@Valid @ModelAttribute("contactForm") ContactForm form,
                         BindingResult bindingResult,
                         RedirectAttributes ra) {
        if (bindingResult.hasErrors()) {
            ra.addFlashAttribute("org.springframework.validation.BindingResult.contactForm", bindingResult);
            ra.addFlashAttribute("contactForm", form);
            return "redirect:/contacto#form-contacto";
        }
        contactService.validateAndAccept(form);
        ra.addFlashAttribute("contactSuccess", "¡Gracias! Tu mensaje fue recibido. Te responderemos pronto.");
        return "redirect:/contacto#form-contacto";
    }
}
