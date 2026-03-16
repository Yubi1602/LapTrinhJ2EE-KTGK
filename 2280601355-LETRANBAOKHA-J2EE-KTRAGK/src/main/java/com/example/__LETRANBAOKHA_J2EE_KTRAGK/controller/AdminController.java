package com.example.__LETRANBAOKHA_J2EE_KTRAGK.controller;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Course;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/courses")
@RequiredArgsConstructor
public class AdminController {
    private final CourseService courseService;

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("course", new Course());
        return "admin/course-add";
    }

    @PostMapping("/add")
    public String save(@ModelAttribute Course course,
                       @RequestParam("imageFile") org.springframework.web.multipart.MultipartFile imageFile) {
        if (!imageFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                java.nio.file.Path path = java.nio.file.Paths.get("./uploads/" + fileName);
                java.nio.file.Files.createDirectories(path.getParent());
                java.nio.file.Files.write(path, imageFile.getBytes());
                course.setImage("/uploads/" + fileName);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        }
        courseService.save(course);
        // FIX LỖI 404: Đổi từ "/admin/courses" thành "/"
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getById(id));
        return "admin/course-edit";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Course course,
                         @RequestParam("imageFile") org.springframework.web.multipart.MultipartFile imageFile) {
        Course existingCourse = courseService.getById(course.getId());
        if (!imageFile.isEmpty()) {
            try {
                String fileName = System.currentTimeMillis() + "_" + imageFile.getOriginalFilename();
                java.nio.file.Path path = java.nio.file.Paths.get("./uploads/" + fileName);
                java.nio.file.Files.write(path, imageFile.getBytes());
                course.setImage("/uploads/" + fileName);
            } catch (java.io.IOException e) {
                e.printStackTrace();
            }
        } else {
            course.setImage(existingCourse.getImage());
        }
        courseService.save(course);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, org.springframework.web.servlet.mvc.support.RedirectAttributes redirectAttributes) {
        Course course = courseService.getById(id);

        // Kiểm tra logic ngăn xóa nếu có người đăng ký (Câu 10 UX)
        if (course != null && course.getEnrollments() != null && !course.getEnrollments().isEmpty()) {
            redirectAttributes.addFlashAttribute("errorMessage", "Không thể xóa môn đang có sinh viên học!");
            return "redirect:/";
        }

        courseService.delete(id);
        redirectAttributes.addFlashAttribute("message", "Đã xóa học phần thành công!");
        return "redirect:/";
    }
}