package com.example.student_management.student;

import lombok.RequiredArgsConstructor;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

@ShellComponent
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @ShellMethod(value = "Create a student")
    public String createStudent(Student student){
        studentService.createStudent(student);

        return "Student added";

    }
}
