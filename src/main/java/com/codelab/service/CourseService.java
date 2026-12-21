package com.codelab.service;

import com.codelab.model.Course;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CourseService {
    private final List<Course> courses = List.of(
            new Course("java-desde-cero", "Java desde cero", "Inicial",
                    "Aprende la base de Java con ejercicios prácticos y proyectos pequeños.", "Ana Torres"),
            new Course("spring-boot-web", "Spring Boot Web", "Intermedio",
                    "Construye aplicaciones web con Spring Boot, MVC y Thymeleaf.", "Luis Pérez"),
            new Course("testing-automatizado", "Testing automatizado con Java", "Intermedio",
                    "Domina JUnit y pruebas automatizadas para proyectos reales.", "Marta Ríos"),
            new Course("selenium-e2e", "Selenium E2E para web apps", "Avanzado",
                    "Automatiza flujos críticos de usuario con Selenium WebDriver.", "Carlos Vega")
    );

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public List<Course> search(String query, String nivel) {
        String q = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        String n = nivel == null ? "" : nivel.trim().toLowerCase(Locale.ROOT);
        return courses.stream()
                .filter(c -> q.isEmpty()
                        || c.getNombre().toLowerCase(Locale.ROOT).contains(q)
                        || c.getDescripcion().toLowerCase(Locale.ROOT).contains(q)
                        || c.getInstructor().toLowerCase(Locale.ROOT).contains(q))
                .filter(c -> n.isEmpty() || c.getNivel().toLowerCase(Locale.ROOT).equals(n))
                .sorted(Comparator.comparing(Course::getNombre))
                .collect(Collectors.toList());
    }

    public Optional<Course> findBySlug(String slug) {
        if (slug == null) return Optional.empty();
        return courses.stream().filter(c -> c.getSlug().equals(slug)).findFirst();
    }

    public List<String> niveles() {
        return courses.stream().map(Course::getNivel).distinct().sorted().toList();
    }
}
