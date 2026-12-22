package com.codelab.controller;

import com.codelab.model.Course;
import com.codelab.service.CourseService;
import com.codelab.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class HomeController {
    private final CourseService courseService;
    private final TaskService taskService;

    public HomeController(CourseService courseService, TaskService taskService) {
        this.courseService = courseService;
        this.taskService = taskService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredCourses", courseService.findAll().stream().limit(3).toList());
        model.addAttribute("tasks", taskService.findAll());
        return "index";
    }

    @GetMapping("/cursos")
    public String cursos(@RequestParam(value = "q", required = false) String q,
                         @RequestParam(value = "nivel", required = false) String nivel,
                         Model model) {
        model.addAttribute("courses", courseService.search(q, nivel));
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("nivelActivo", nivel == null ? "" : nivel);
        model.addAttribute("niveles", courseService.niveles());
        return "cursos";
    }

    @GetMapping("/cursos/{slug}")
    public String cursoDetalle(@PathVariable String slug, Model model) {
        Course course = courseService.findBySlug(slug)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        model.addAttribute("course", course);
        return "curso-detalle";
    }

    @GetMapping("/ruta")
    public String ruta() {
        return "ruta";
    }

    @GetMapping("/acerca")
    public String acerca() {
        return "acerca";
    }

    @PostMapping("/tareas")
    public String crearTarea(@RequestParam("titulo") String titulo, RedirectAttributes ra) {
        try {
            taskService.create(titulo);
            ra.addFlashAttribute("taskMessage", "Tarea agregada.");
        } catch (IllegalArgumentException e) {
            ra.addFlashAttribute("taskError", e.getMessage());
        }
        return "redirect:/#gestor-tareas";
    }

    @PostMapping("/tareas/{id}/toggle")
    public String toggleTarea(@PathVariable long id) {
        taskService.toggle(id);
        return "redirect:/#gestor-tareas";
    }

    @PostMapping("/tareas/{id}/eliminar")
    public String eliminarTarea(@PathVariable long id) {
        taskService.delete(id);
        return "redirect:/#gestor-tareas";
    }
}
