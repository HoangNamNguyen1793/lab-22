package com.likelion.service.impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.likelion.dto.StudentDto;
import com.likelion.entity.Student;
import com.likelion.mapper.StudentMapper;
import com.likelion.repository.StudentRepository;
import com.likelion.service.StudentService;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;



@AllArgsConstructor
@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentDto> getallStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public StudentDto getStudentById(Long id) {
        return studentRepository.findById(id)
                .map(studentMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Student not found"));
    }


    @Override
    public void createStudent(StudentDto studentDto) {
        Optional.ofNullable(studentRepository.findByEmail(studentDto.getEmail()))
                .ifPresentOrElse(
                        existing -> {
                            throw new IllegalArgumentException(
                                    "Student already exists with email: " + studentDto.getEmail());
                        },
                        () -> {
                            Student newStudent = studentMapper.toEntity(studentDto);
                            studentRepository.save(newStudent);
                        });
    }

    @Override
    public void updateStudent(Long id, StudentDto studentDto) {
        studentRepository.findById(id)
                .ifPresentOrElse(
                        existing -> {
                            studentMapper.updateEntity(studentDto, existing);
                            studentRepository.save(existing);
                        },
                        () -> {
                            throw new NoSuchElementException("Student not found with id: " + id);
                        });
    }

    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}
