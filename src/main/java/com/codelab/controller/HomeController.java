package com.codelab.controller;

import com.codelab.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    private final CourseService courseService;

    public HomeController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredCourses", courseService.findAll().stream().limit(3).toList());
        return "index";
    }

    @GetMapping("/cursos")
    public String cursos(@RequestParam(value = "q", required = false) String q,
                         @RequestParam(value = "nivel", required = false) String nivel,
                         Model model) {
        model.addAttribute("courses", courseService.search(q, nivel));
        model.addAttribute("niveles", courseService.niveles());
        model.addAttribute("q", q == null ? "" : q);
        model.addAttribute("nivelActivo", nivel == null ? "" : nivel);
        return "cursos";
    }
}
