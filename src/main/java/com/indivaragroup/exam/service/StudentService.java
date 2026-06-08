package com.indivaragroup.exam.service;

import com.indivaragroup.exam.model.Student;
import com.indivaragroup.exam.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public void addStudent(Student student){
        if (student.getId() == null || student.getName() == null) {
            throw new IllegalArgumentException("Student ID and Name cannot be null");
        }
        studentRepository.save(student);
    }
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Student getStudentById(String id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student with ID " + id + " not found!"));
    }
}
