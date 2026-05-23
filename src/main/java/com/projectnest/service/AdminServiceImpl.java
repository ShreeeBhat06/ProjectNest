package com.projectnest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projectnest.model.Admin;
import com.projectnest.model.Faculty;
import com.projectnest.model.Student;
import com.projectnest.repository.AdminRepository;
import com.projectnest.repository.FacultyRepository;
import com.projectnest.repository.PortfolioRepository;
import com.projectnest.repository.ProjectRepository;
import com.projectnest.repository.StudentRepository;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private AdminRepository adminRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private PortfolioRepository portfolioRepository;

    // ---------- Admin Login ----------
    @Override
    public Admin checkadminlogin(String uname, String pwd) {
        Admin admin = adminRepository.checkadminlogin(uname);
        if (admin != null && passwordEncoder.matches(pwd, admin.getPassword())) {
            return admin;
        }
        return null;
    }

    // ---------- Faculty Management ----------
    @Override
    public String FacultyRegistration(Faculty fac) {
        fac.setPassword(passwordEncoder.encode(fac.getPassword()));
        facultyRepository.save(fac);
        return "Faculty Registered Successfully";
    }

    @Override
    public List<Faculty> ViewAllFaculties() {
        return facultyRepository.findAll();
    }

    @Override
    public String updatefacultystatus(String status, int fid) {
        facultyRepository.updateFacultyStatus(status, fid);
        return "Faculty Status Updated Successfully";
    }

    @Override
    public String deletefac(int fid) {
        facultyRepository.deleteById(fid);
        return "Faculty Deleted Successfully";
    }

    @Override
    public long faccount() {
        return facultyRepository.count();
    }

     @Override
    public List<Faculty> getPendingFaculties() {
        return facultyRepository.findByStatus("pending");
    }

    @Override
    public void updateFacultyStatus(String status, int id) {
        facultyRepository.updateFacultyStatus(status, id);
    }

    // ---------- Student Management ----------
    @Override
    public String StudentRegistration(Student stu) {
        stu.setPassword(passwordEncoder.encode(stu.getPassword()));
        studentRepository.save(stu);
        return "Student Registered Successfully";
    }

    @Override
    public List<Student> ViewAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public String updatestudentstatus(String status, int sid) {
        studentRepository.updateStudentStatus(status, sid);
        return "Student Status Updated Successfully";
    }

    @Override
    public String deletestu(int sid) {
        studentRepository.deleteById(sid);
        return "Student Deleted Successfully";
    }

    @Override
    public long stucount() {
        return studentRepository.count();
    }

    @Override
    public long projectCount() {
        return projectRepository.count();
    }

    @Override
    public long portfolioCount() {
        return portfolioRepository.count();
    }

     @Override
     public List<Student> getPendingStudents() {
     return studentRepository.findByStatus("pending");
    }


    // @Override
    // public Object projectCount() {
    // throw new UnsupportedOperationException("Unimplemented method
    // 'projectCount'");
    // }

    // @Override
    // public Object portfolioCount() {
    // throw new UnsupportedOperationException("Unimplemented method
    // 'portfolioCount'");
    // }
}
