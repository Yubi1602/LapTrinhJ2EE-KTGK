package com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    Optional<Student> findByUsername(String username);
}