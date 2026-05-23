package com.projectnest.service;

import java.util.List;

import com.projectnest.model.Student;

public interface StudentService {

    // ---------- Student Authentication ----------
    Student checkstulogin(String stuemail, String stupwd);

    // ---------- Student Profile Management ----------
    String updateStudentProfile(Student student);

    Student displayStudentbyID(int sid);

    // ---------- Password Utilities ----------
    String encryptPassword(String plainPassword);

    boolean verifyPassword(String plainPassword, String hashedPassword);

    String registerStudent(Student student);

    Student checkStudentLogin(String email, String password);

    List<Student> getAllStudents();

     List<Student> getPendingStudents();

     String updatestudentstatus(String status, int sid);

    String deleteStudentById(int id);

    Student displayStudentById(int id);


}
