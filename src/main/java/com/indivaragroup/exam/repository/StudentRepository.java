package com.indivaragroup.exam.repository;

import com.indivaragroup.exam.model.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentRepository {

    private final List<Student> students = new ArrayList<>();

    public void save(Student student){
        students.add(student);
    }
    public List<Student> findAll(){
        return students;
    }
    public Optional<Student> findById(String id){
        return students.stream().filter(student -> student.getId().equals(id)).findFirst();
    }
}
