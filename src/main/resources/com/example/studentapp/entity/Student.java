package com.example.studentapp.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // H2 supports IDENTITY
    private Long id;

    @Column(nullable = false)
    private String name;

    private String department;

    private Double gpa;

    public Student() {}

    public Student(String name, String department, Double gpa) {
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    // getters & setters
    public Long getId() {
        return id;
    }

    // no setter for id if you prefer immutability
    public void setId(Long id) { this.id = id; }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getGpa() {
        return gpa;
    }

    public void setGpa(Double gpa) {
        this.gpa = gpa;
    }
}
