package com.example.student_management.student;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public void createStudent(Student student) {
        studentRepository.save(new Student(student.getName(), student.getEmail()));
    }
}
