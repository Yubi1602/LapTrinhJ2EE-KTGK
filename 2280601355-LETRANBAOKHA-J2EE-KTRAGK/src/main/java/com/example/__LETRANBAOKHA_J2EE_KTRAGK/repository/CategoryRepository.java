package com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {}