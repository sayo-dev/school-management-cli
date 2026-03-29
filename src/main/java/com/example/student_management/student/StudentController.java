package com.example.student_management.student;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
public class StudentController {

    private final StudentService studentService;

    @PostMapping("/save")
    public String createStudent(@RequestBody Student student) {

        studentService.createStudent(student);

        return "User saved successfully";
    }

}
