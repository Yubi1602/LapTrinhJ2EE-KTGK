package com.example.__LETRANBAOKHA_J2EE_KTRAGK.controller;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Course;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Student;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.CourseService;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.service.StudentService; // Thêm Service này
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.security.core.Authentication; // Thêm cái này
import org.springframework.security.core.context.SecurityContextHolder; // Thêm cái này
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final CourseService courseService;
    private final StudentService studentService; // Khai báo StudentService

    @GetMapping({"/", "/index"})
    public String index(Model model, @RequestParam(name = "page", defaultValue = "1") int pageNo) {
        int pageSize = 6;
        Page<Course> page = courseService.getAllPaginated(pageNo, pageSize);

        model.addAttribute("courses", page.getContent());
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("currentPage", pageNo);

        // LOGIC KIỂM TRA MÔN ĐÃ ĐĂNG KÝ
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() &&
                auth.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("STUDENT"))) {

            try {
                String username = auth.getName();
                Student student = studentService.findByUsername(username);

                // Lấy danh sách ID các môn đã đăng ký
                List<Long> enrolledCourseIds = student.getEnrolledCourses().stream()
                        .map(Course::getId)
                        .collect(Collectors.toList());

                model.addAttribute("enrolledCourseIds", enrolledCourseIds);
            } catch (Exception e) {
                // Nếu không tìm thấy student trong DB thì bỏ qua
            }
        }

        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam("keyword") String keyword, Model model) {
        model.addAttribute("courses", courseService.searchByName(keyword));
        model.addAttribute("totalPages", 0);
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}