package com.projectnest.model;

import jakarta.persistence.*;

@Entity
@Table(name = "project_table")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "project_id")
    private int id;

    @ManyToOne
    @JoinColumn(name = "stu_id", nullable = false)
    private Student student;

    // <-- ADDED: faculty relation (nullable)
    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = true)
    private Faculty faculty;

    @Column(name = "project_number", nullable = false, length = 100)
    private String projectNumber;

    @Column(name = "project_name", nullable = false, length = 100)
    private String name;

    @Column(name = "project_desc", nullable = false, length = 500)
    private String description;

    @Column(name = "feedback", length = 1000)
    private String feedback;

    @Lob
    @Column(name = "file", columnDefinition = "LONGBLOB")
    private byte[] file;

    @Column(name = "status", length = 255)
    private String status;

    @Column(name = "department", length = 255)
    private String department;

    // Getters / Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Faculty getFaculty() { return faculty; }
    public void setFaculty(Faculty faculty) { this.faculty = faculty; }

    public String getProjectNumber() { return projectNumber; }
    public void setProjectNumber(String projectNumber) { this.projectNumber = projectNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFeedback() { return feedback; }
    public void setFeedback(String feedback) { this.feedback = feedback; }

    public byte[] getFile() { return file; }
    public void setFile(byte[] file) { this.file = file; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Project)) return false;
        Project project = (Project) o;
        return id == project.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
