package com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    List<Course> findByNameContainingIgnoreCase(String name);
}
