package com.projectnest.model;

import java.sql.Blob;
import jakarta.persistence.*;

@Entity
@Table(name = "portfolio_table")
public class Portfolio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "portfolio_id")
    private int id;

    @Column(name = "role", nullable = false, length = 500)
    private String role;

    @Column(name = "skills", nullable = false, length = 500)
    private String skills;

    @Column(name = "file", nullable = false)
    private Blob file; // Binary Large Object

    @ManyToOne
    @JoinColumn(name = "student_id",nullable = false)
    private Student student;

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    // --- Getters & Setters ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public Blob getFile() {
        return file;
    }

    public void setFile(Blob file) {
        this.file = file;
    }

}
