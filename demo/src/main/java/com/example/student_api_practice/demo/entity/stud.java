package com.example.student_api_practice.demo.entity;

import jakarta.persistence.*;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@Entity
@Table(name = "stud_table")
public class stud {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="rollno")
    private Long rollno;
    @Column(name = "name")
    private String name;
    @Column(name = "age")
    private int age;
    @Column(name = "grade")
    private String grade;

    public stud(Long rollno, String name, int age, String grade) {
        this.rollno = rollno;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }
    public stud() {}

    public Long getRollno() {
        return rollno;
    }

    public void setRollno(Long rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

}
