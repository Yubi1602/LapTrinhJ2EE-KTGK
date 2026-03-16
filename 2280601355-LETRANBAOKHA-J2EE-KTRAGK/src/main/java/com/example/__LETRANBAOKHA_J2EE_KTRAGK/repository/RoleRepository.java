package com.example.__LETRANBAOKHA_J2EE_KTRAGK.repository;

import com.example.__LETRANBAOKHA_J2EE_KTRAGK.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
}