package com.example.__LETRANBAOKHA_J2EE_KTRAGK.controller;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Student;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // Đã sửa: Phải dùng org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute Student student) {
        studentService.registerStudent(student);
        // Đăng ký xong đá về trang login
        return "redirect:/login";
    }
}