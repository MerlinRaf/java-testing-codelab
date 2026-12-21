package com.codelab.controller;

import com.codelab.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    private final CourseService courseService;

    public HomeController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredCourses", courseService.findAll());
        return "index";
    }

    @GetMapping("/cursos")
    public String cursos(Model model) {
        model.addAttribute("courses", courseService.findAll());
        return "cursos";
    }
}
