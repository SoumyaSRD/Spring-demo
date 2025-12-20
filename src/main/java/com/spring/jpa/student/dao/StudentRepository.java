package com.spring.jpa.student.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.jpa.student.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
    boolean existsByEmail(String email);
}
