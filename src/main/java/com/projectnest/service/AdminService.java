package com.projectnest.service;

import java.util.List;
import com.projectnest.model.Admin;
import com.projectnest.model.Faculty;
import com.projectnest.model.Student;

public interface AdminService {

    // ---------- Faculty Management ----------
    String FacultyRegistration(Faculty fac);
    List<Faculty> ViewAllFaculties();
    Admin checkadminlogin(String uname, String pwd);
    String updatefacultystatus(String status, int fid);
    String deletefac(int fid);
    long faccount();

    // ---------- Student Management ----------
    String StudentRegistration(Student stu);
    List<Student> ViewAllStudents();
    String updatestudentstatus(String status, int sid);
    String deletestu(int sid);
    long stucount();

    // ---------- Additional Counts ----------
    long projectCount();
    long portfolioCount();

    // ---------- Approval Methods ----------
    List<Faculty> getPendingFaculties();
    void updateFacultyStatus(String status, int id);

    List<Student> getPendingStudents();
}
