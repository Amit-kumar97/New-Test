package com.test.New.Test;

import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class StudentRepository {

    Map<Integer, Student> studentDb = new HashMap<>();

    public StudentRepository(){
    }

    public Student getStudent(int admnNo) {
        return this.studentDb.get(admnNo);
    }

    public Student getStudentByPathVariable(int admnNo) {
        return this.studentDb.get(admnNo);
    }

    public void addStudent(Student student) {
    }

    public List<String> getAllStudnet() {
        List<String> students = new ArrayList<>();
        Iterator<Integer> var2 = this.studentDb.keySet().iterator();

        while(var2.hasNext()) {
            Integer id = (Integer)var2.next();
            students.add(((Student)this.studentDb.get(id)).getName());
        }

        return students;
    }
}
