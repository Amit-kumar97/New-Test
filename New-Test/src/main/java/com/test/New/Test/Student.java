package com.test.New.Test;

import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
public class Student {
    private int admnNo;
    private String name;
    private int age;
    private String email;
    private String course;

    public Student(){
    }

    public Student(int admnNo, String name, int age, String email, String course){
        this.admnNo = admnNo;
        this.name = name;
        this.age = age;
        this.email = email;
        this.course = course;
    }

    public int getAdmnNo() {
        return this.admnNo;
    }

    public void setAdmnNo(int admnNo) {
        this.admnNo = admnNo;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return this.age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
