package com.test.New.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class StudentController {
    @Autowired
    StudentService studentService;

    public StudentController(){
    }

    @PostMapping({"/add-student"})
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        String message = this.studentService.addStudent(student);
        return new ResponseEntity<>(message, HttpStatus.CREATED);
    }

    @GetMapping({"/get-student"})
    public ResponseEntity<Student> getStudent(@RequestParam("id") int admnNo){
        Student student = this.studentService.getStudent(admnNo);
        return new ResponseEntity<>(student, HttpStatus.OK);
    }

    @GetMapping({"/get-student-by-path/{id}"})
    public Student getStudentByPathVariable(@PathVariable("id") int admnNo){
        return this.studentService.getStudentByPathVariable(admnNo);
    }

    @GetMapping({"/get-all-student"})
    public ResponseEntity<List<String>> getAllStudents() {
        List<String> students = this.studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.FOUND);
    }
}
