package com.docker.student_app.controller;

import com.docker.student_app.entity.Student;
import com.docker.student_app.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/students")
    public List<Student> getStudents(){
        return studentService.getAllStudents();
    }

    //for learning and testing fast i am using get , use post instead.
    @GetMapping("/add")
    public Student addStudent(){
        return studentService.addStudent();
    }
}
