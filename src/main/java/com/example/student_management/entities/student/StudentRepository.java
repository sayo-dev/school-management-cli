package com.example.student_management.entities.student;

import jakarta.annotation.PostConstruct;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
//@RequiredArgsConstructor
public class StudentRepository {


    private final JdbcTemplate jdbcTemplate;

    public StudentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public void save(Student student) {

        jdbcTemplate.update("INSERT INTO student (name, email) VALUES (?, ?)",
                student.getName(), student.getEmail()
        );

    }

    public List<Student> getAll() {

        return jdbcTemplate.query("SELECT * FROM student",
                (rs, rowNum) -> new Student(
                        rs.getLong("id"),
                        rs.getString("name"),
                        rs.getString("email")
                ));
    }


}
