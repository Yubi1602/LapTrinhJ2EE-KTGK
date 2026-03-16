package com.example.__LETRANBAOKHA_J2EE_KTRAGK.service;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Role;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Student;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository.RoleRepository;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    // Hàm dùng để đăng ký mới (có mã hóa mật khẩu)
    // Trong StudentService.java

    public void registerStudent(Student student) {
        // 1. Mã hóa mật khẩu
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // 2. Xác định Role dựa trên username (Logic đặc biệt cho Admin)
        String roleName = student.getUsername().equalsIgnoreCase("admin") ? "ADMIN" : "STUDENT";

        Role role = roleRepository.findByName(roleName);

        // Nếu trong DB chưa có Role này thì tự tạo mới luôn cho đỡ lỗi
        if (role == null) {
            role = new Role();
            role.setName(roleName);
            roleRepository.save(role);
        }

        // 3. Gán quyền và lưu
        student.setRoles(Collections.singleton(role));
        studentRepository.save(student);
    }

    // FIX LỖI: Thêm hàm này để EnrollController có thể gọi
    @Transactional
    public void saveStudent(Student student) {
        studentRepository.save(student);
    }

    public Student findByUsername(String username) {
        return studentRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên: " + username));
    }
}