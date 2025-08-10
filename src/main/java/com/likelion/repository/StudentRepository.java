package com.likelion.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.likelion.entity.Student;

public interface  StudentRepository extends JpaRepository<Student, Long> {
    Student findByEmail(String email);
}
