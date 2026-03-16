package com.example.__LETRANBAOKHA_J2EE_KTRAGK.controller;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.CourseService;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {
    private final CourseService courseService;
    private final EnrollmentService enrollmentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAll());
        return "course-list";
    }

    @PostMapping("/register/{id}")
    public String register(@PathVariable Long id, Principal principal) {
        // Sau này sẽ lấy sinh viên đang đăng nhập qua principal
        return "redirect:/courses";
    }
}