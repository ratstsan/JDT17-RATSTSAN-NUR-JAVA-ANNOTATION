package com.indivaragroup.exam.runner;

import com.indivaragroup.exam.model.Student;
import com.indivaragroup.exam.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StudentRunner implements CommandLineRunner {

    private final StudentService studentService;

    public StudentRunner(StudentService studentService){
        this.studentService = studentService;
    }
    @Override
    public void run(String... args) throws Exception{
        System.out.println("Challenge kedelapan :");
        studentService.addStudent(new Student("1", "Budi"));
        studentService.addStudent(new Student("2", "Andi"));
        studentService.addStudent(new Student("3", "Siti"));
        Student foundStudent = studentService.getStudentById("2");
        System.out.println("Student by id : " + foundStudent.getName());
        System.out.println("All Students :");
        List<Student> allStudents = studentService.getAllStudents();
        for (Student student : allStudents) {
            System.out.println(student.getId() + " - " + student.getName());
        }
    }
}
