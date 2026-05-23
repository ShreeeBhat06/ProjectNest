package com.projectnest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projectnest.model.Student;
import com.projectnest.repository.StudentRepository;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public String registerStudent(Student student) {
        // Email already exists?
        if (studentRepository.findByEmail(student.getEmail()) != null) {
            return "Email already registered!";
        }

        student.setPassword(passwordEncoder.encode(student.getPassword()));
        student.setStatus("Pending");

        studentRepository.save(student);
        return "Student Registered Successfully! Waiting for Admin Approval.";
    }

    // ---------- Student Authentication ----------
    @Override
    public Student checkstulogin(String stuemail, String stupwd) {
        Student student = studentRepository.findByEmail(stuemail);
        if (student != null && passwordEncoder.matches(stupwd, student.getPassword())) {
            return student;
        }
        return null;
    }

    @Override
    public List<Student> getPendingStudents() {
        return studentRepository.findByStatus("Pending");
    }

    @Override
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    @Override
    public String deleteStudentById(int id) {
        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }

    @Override
    public Student displayStudentById(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    // ---------- Student Profile Management ----------
    @Override
    public String updateStudentProfile(Student student) {
        Optional<Student> optionalStudent = studentRepository.findById(student.getId());
        if (optionalStudent.isPresent()) {
            Student s = optionalStudent.get();

            s.setContact(student.getContact());
            s.setDateofbirth(student.getDateofbirth());
            s.setDepartment(student.getDepartment());
            s.setGender(student.getGender());
            s.setLocation(student.getLocation());
            s.setName(student.getName());

            // Encode password only if changed
            if (student.getPassword() != null && !student.getPassword().isBlank()) {
                s.setPassword(passwordEncoder.encode(student.getPassword()));
            }

            studentRepository.save(s);
            return "Student Profile Updated Successfully";
        }
        return "Student Not Found";
    }

    @Override
    public Student displayStudentbyID(int sid) {
        return studentRepository.findById(sid).orElse(null);
    }

    // ---------- Password Utilities ----------
    @Override
    public String encryptPassword(String plainPassword) {
        return passwordEncoder.encode(plainPassword);
    }

    @Override
    public boolean verifyPassword(String plainPassword, String hashedPassword) {
        return passwordEncoder.matches(plainPassword, hashedPassword);
    }

    @Override
    public Student checkStudentLogin(String email, String password) {
        Student student = studentRepository.findByEmail(email);
        if (student != null && passwordEncoder.matches(password, student.getPassword())) {
            return student;
        }
        return null;
    }
  


@Override
public String updatestudentstatus(String status, int sid) {
    studentRepository.updateStudentStatus(status, sid);
    return "Student Status Updated Successfully";
}



}
