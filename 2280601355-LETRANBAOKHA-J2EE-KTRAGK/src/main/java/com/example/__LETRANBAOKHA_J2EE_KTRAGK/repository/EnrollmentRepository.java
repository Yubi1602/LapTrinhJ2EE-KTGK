package com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Course;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Enrollment;
import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudent(Student student);
    boolean existsByStudentAndCourse(Student student, Course course);
}