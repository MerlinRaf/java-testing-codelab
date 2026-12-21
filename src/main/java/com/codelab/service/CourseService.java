package com.codelab.service;

import com.codelab.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    private final List<Course> courses = List.of(
            new Course("java-desde-cero", "Java desde cero", "Inicial", "Aprende la base de Java con ejercicios prácticos."),
            new Course("spring-boot-web", "Spring Boot Web", "Intermedio", "Construye aplicaciones web con Spring Boot y Thymeleaf."),
            new Course("testing-automatizado", "Testing automatizado con Java", "Intermedio", "Da tus primeros pasos con pruebas automatizadas en Java.")
    );

    public List<Course> findAll() {
        return courses;
    }
}
