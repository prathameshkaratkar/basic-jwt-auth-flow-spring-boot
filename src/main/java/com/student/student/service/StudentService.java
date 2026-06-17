package com.student.student.service;

import com.student.student.entity.Student;
import com.student.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository repository;

    public List<Student> getAllStudents () {
        return repository.findAll();
    }
}
