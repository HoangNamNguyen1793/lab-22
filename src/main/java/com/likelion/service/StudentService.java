package com.likelion.service;

import java.util.List;


import com.likelion.dto.StudentDto;

public interface StudentService {
    List<StudentDto> getallStudents();
    StudentDto getStudentById(Long id);
    void createStudent(StudentDto studentDto);
    void updateStudent(Long id, StudentDto studentDto);
    void deleteStudent(Long id);
}

