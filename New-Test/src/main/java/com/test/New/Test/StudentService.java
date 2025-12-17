package com.test.New.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public StudentService(){
    }

    public Student getStudent(int admnNo) {
//        System.out.println(this.studentRepository.getStudent(admnNo).getName());
        return this.studentRepository.getStudent(admnNo);
    }

    public Student getStudentByPathVariable(int admnNo) {
        return this.studentRepository.getStudentByPathVariable(admnNo);
    }

    public String addStudent(Student student) {
        this.studentRepository.addStudent(student);
        return "Student added Successfully !!";
    }

    public List<String> getAllStudents() {
        return this.studentRepository.getAllStudnet();
    }
}
