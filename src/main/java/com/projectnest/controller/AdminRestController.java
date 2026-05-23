// package com.projectnest.controller;

// import com.projectnest.model.Faculty;
// import com.projectnest.model.Student;
// import com.projectnest.service.AdminService;

// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.http.ResponseEntity;
// import org.springframework.web.bind.annotation.*;

// import java.util.List;

// @RestController
// @RequestMapping("/admin")   // All APIs start with /admin
// public class AdminRestController {

//     @Autowired
//     private AdminService adminService;

//     // ---------- ADMIN LOGIN ----------
//     // // If using database login
//     // @PostMapping("/login")
//     // public ResponseEntity<?> checkAdminLogin(@RequestParam String uname,
//     //                                          @RequestParam String pwd) {
//     //     Admin admin = adminService.checkadminlogin(uname, pwd);
//     //     if (admin != null) {
//     //         return ResponseEntity.ok(admin);
//     //     } else {
//     //         return ResponseEntity.status(401).body("Invalid username or password");
//     //     }
//     // }

//     // ---------- FACULTY MANAGEMENT ----------
//     @PostMapping("/faculty/register")
//     public ResponseEntity<String> registerFaculty(@RequestBody Faculty faculty) {
//         String msg = adminService.FacultyRegistration(faculty);
//         return ResponseEntity.ok(msg);
//     }

//     @GetMapping("/faculties")
//     public ResponseEntity<List<Faculty>> getAllFaculties() {
//         return ResponseEntity.ok(adminService.ViewAllFaculties());
//     }

//     @PutMapping("/faculty/status/{id}")
//     public ResponseEntity<String> updateFacultyStatus(@PathVariable int id,
//                                                       @RequestParam String status) {
//         adminService.updatefacultystatus(status, id);
//         return ResponseEntity.ok("Faculty status updated successfully");
//     }

//     @DeleteMapping("/faculty/{id}")
//     public ResponseEntity<String> deleteFaculty(@PathVariable int id) {
//         adminService.deletefac(id);
//         return ResponseEntity.ok("Faculty deleted successfully");
//     }

//     @GetMapping("/faculties/count")
//     public ResponseEntity<Long> getFacultyCount() {
//         return ResponseEntity.ok(adminService.faccount());
//     }

//     // ---------- STUDENT MANAGEMENT ----------
//     @PostMapping("/student/register")
//     public ResponseEntity<String> registerStudent(@RequestBody Student student) {
//         String msg = adminService.StudentRegistration(student);
//         return ResponseEntity.ok(msg);
//     }

//     @GetMapping("/students")
//     public ResponseEntity<List<Student>> getAllStudents() {
//         return ResponseEntity.ok(adminService.ViewAllStudents());
//     }

//     @PutMapping("/student/status/{id}")
//     public ResponseEntity<String> updateStudentStatus(@PathVariable int id,
//                                                       @RequestParam String status) {
//         adminService.updatestudentstatus(status, id);
//         return ResponseEntity.ok("Student status updated successfully");
//     }

//     @DeleteMapping("/student/{id}")
//     public ResponseEntity<String> deleteStudent(@PathVariable int id) {
//         adminService.deletestu(id);
//         return ResponseEntity.ok("Student deleted successfully");
//     }

//     @GetMapping("/students/count")
//     public ResponseEntity<Long> getStudentCount() {
//         return ResponseEntity.ok(adminService.stucount());
//     }
// }
