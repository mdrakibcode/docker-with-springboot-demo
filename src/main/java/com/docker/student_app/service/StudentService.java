package com.docker.student_app.service;

import com.docker.student_app.entity.Student;
import com.docker.student_app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student addStudent() {
        Student student=new Student("Messi",38);
        return studentRepository.save(student);
    }
}
