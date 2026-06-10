package com.vcube.studentmanagementapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.studentmanagementapp.model.Students;

@Repository
public interface StudentRepo extends JpaRepository<Students, Integer> {

	Students findByEmail(String email);

    boolean existsByEmail(String email);
}
