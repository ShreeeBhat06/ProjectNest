package com.projectnest.controller;

import com.projectnest.model.Faculty;
import com.projectnest.model.Portfolio;
import com.projectnest.model.Student;
import com.projectnest.service.AdminService;
import com.projectnest.service.FacultyService;
import com.projectnest.service.PortfolioService;
import com.projectnest.service.ProjectService;
import com.projectnest.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import org.springframework.ui.Model;


@Controller
public class AdminController {

    @Autowired
    private AdminService adminService;

    @Autowired
    private FacultyService facultyService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private PortfolioService portfolioService;

    @Autowired
    private ProjectService projectService;



    // -------------------- PAGE MAPPINGS --------------------

    @GetMapping("/adminlogin")
    public String adminLoginPage() {
        return "adminlogin";
    }

    @GetMapping("/adminhome")
    public ModelAndView adminHomePage() {
        ModelAndView mv = new ModelAndView("adminhome");
        mv.addObject("totalStudents", adminService.stucount());
        mv.addObject("totalFaculty", adminService.faccount());
        mv.addObject("totalProjects", adminService.projectCount());
        mv.addObject("totalPortfolios", adminService.portfolioCount());
        return mv;
    }

    // ---------- FACULTY VIEWS ----------
    @GetMapping("/viewallfaculties")
public ModelAndView viewAllFaculties() {

    List<Faculty> list = facultyService.getAllFaculties();

    ModelAndView mv = new ModelAndView("faculties-view");
    mv.addObject("faclist", list);
    mv.addObject("faccount", list.size());

    return mv;
}


    @GetMapping("/facreg")
public ModelAndView facultyRegistrationPage() {
    ModelAndView mv = new ModelAndView("facreg");
    mv.addObject("faculty", new Faculty()); // important for th:object
    return mv;
}


@PostMapping("/insertfac")
public ModelAndView insertFaculty(@ModelAttribute("faculty") Faculty faculty) {
    ModelAndView mv = new ModelAndView();
    try {
        faculty.setStatus("pending"); // default status
        String msg = adminService.FacultyRegistration(faculty);

        // ✅ Redirect to login page with success message
        mv.setViewName("redirect:/facultylogin");
        mv.addObject("message", "Registration successful! Please log in.");
    } catch (Exception e) {
        e.printStackTrace();
        mv.setViewName("faculty-registration");
        mv.addObject("error", "Faculty registration failed: " + e.getMessage());
    }
    return mv;
}

   
     @GetMapping("/pending-faculties")
public ModelAndView viewPendingFaculties() {
    List<Faculty> pendingList = adminService.getPendingFaculties();
    ModelAndView mv = new ModelAndView("pending-faculties");
    mv.addObject("pendingList", pendingList);
    return mv;
}

@PostMapping("/approve-faculty")
public String approveFaculty(@RequestParam int id) {
    adminService.updateFacultyStatus("accepted", id);
    return "redirect:/pending-faculties";
}

@PostMapping("/reject-faculty")
public String rejectFaculty(@RequestParam int id) {
    adminService.updateFacultyStatus("rejected", id);
    return "redirect:/pending-faculties";
}

// Display all faculties (pending + others if needed)
@GetMapping("/updatefacstatus")
public ModelAndView viewFacultiesForStatusUpdate() {
    ModelAndView mv = new ModelAndView("faculty-status");
List<Faculty> faclist = adminService.getPendingFaculties();
    mv.addObject("faclist", faclist);
    return mv;
}

// Handle Accept/Reject button clicks
@GetMapping("/updatestatus")
public String updateFacultyStatus(@RequestParam("id") int id,
                                  @RequestParam("status") String status) {
    adminService.updatefacultystatus(status, id);
    return "redirect:/updatefacstatus"; // refresh the page after update
}

@GetMapping("/deletefac")
public String deleteFaculty(@RequestParam("id") int id, RedirectAttributes redirectAttributes) {

    String msg = facultyService.deleteFacultyById(id);
    redirectAttributes.addFlashAttribute("message", msg);

    return "redirect:/faculties-view";
}


// //  Delete faculty by ID
// @PostMapping("/deletefaculty")
// public String deleteFaculty(@RequestParam("fid") int id) {
//     facultyService.deleteFacultyById(id);
//     return "redirect:/faculties-view?success";
// }

// @GetMapping("/viewallfaculties")
// public ModelAndView viewAllFaculties() {
//     List<Faculty> list = facultyService.getAllFaculties();

//     ModelAndView mv = new ModelAndView("faculties-view");
//     mv.addObject("faclist", list);
//     mv.addObject("faccount", list.size());

//     return mv;
// }




    // ---------- STUDENT VIEWS ----------
    @GetMapping("/viewallstus")
    public ModelAndView viewAllStudents() {
        try{
        List<Student> stulist = adminService.ViewAllStudents();
        ModelAndView mv = new ModelAndView("students-view");
        mv.addObject("stulist", stulist);
        mv.addObject("saccount", adminService.stucount());
        return mv;
    }catch(Exception e){
        e.printStackTrace();
        return new ModelAndView("error");
    }
    }

   @GetMapping("/stureg")
public String studentRegistrationPage(Model model) {
    model.addAttribute("student", new Student());
    return "student-registration"; // this must match your stureg.html filename
}
  @PostMapping("/insertstudent")
public ModelAndView insertStudent(@ModelAttribute("student") Student student) {
    ModelAndView mv = new ModelAndView();
    try {
        student.setStatus("pending"); // Default status

        String msg = adminService.StudentRegistration(student);

        //  After successful registration, redirect to login page
        mv.setViewName("redirect:/studentlogin");
        mv.addObject("message", "Registration successful! Please wait for admin approval before login.");
    } catch (Exception e) {
        e.printStackTrace();
        mv.setViewName("student-registration");
        mv.addObject("error", "Student registration failed: " + e.getMessage());
    }
    return mv;
}

   // ✅ Show only Pending Students
@GetMapping("/updatestudentstatus")
public ModelAndView viewPendingStudents() {
    ModelAndView mv = new ModelAndView("student-status");
    List<Student> stulist = adminService.getPendingStudents(); 
    mv.addObject("stulist", stulist);
    return mv;
}

// ✅ Handle Accept/Reject (GET for Thymeleaf buttons)
@GetMapping("/updatestustatus")
public String updateStudentStatus(@RequestParam("id") int id,
                                  @RequestParam("status") String status) {

    adminService.updatestudentstatus(status, id);
    return "redirect:/updatestudentstatus?success";
}

// ✅ Delete Student
@GetMapping("/deletestudent")
public String deleteStudent(@RequestParam("id") int id,
                            RedirectAttributes redirectAttributes) {

    String msg = studentService.deleteStudentById(id);
    redirectAttributes.addFlashAttribute("message", msg);

    return "redirect:/students-view";
}

@GetMapping("/portfolios")
public ModelAndView viewAllPortfolios() {
    List<Portfolio> portfolioList = portfolioService.ViewAllPortfolios();
    ModelAndView mv = new ModelAndView("admin-portfolio-view");
    mv.addObject("portfolioList", portfolioList);
    return mv;
}

// @GetMapping("/projects-view")
// public String viewAllProjects(Model model) {

//     List<Project> projects = projectService.getAllProjects(); // Adjust service name if different
//     model.addAttribute("projects", projects);

//     return "projects-view"; // Thymeleaf template name
// }





    // -------------------- REST ENDPOINTS --------------------
    // These endpoints are for AJAX/API calls, we can still keep /admin prefix

    @RestController
    @RequestMapping("/admin/api")
    static class AdminRestController {

        @Autowired
        private AdminService adminService;

        // ---------- FACULTY MANAGEMENT ----------
        @PostMapping("/faculty/register")
        public ResponseEntity<String> registerFacultyAPI(@RequestBody Faculty faculty) {
            String msg = adminService.FacultyRegistration(faculty);
            return ResponseEntity.ok(msg);
        }

        @PutMapping("/faculty/status/{id}")
        public ResponseEntity<String> updateFacultyStatus(@PathVariable int id, @RequestParam String status) {
            adminService.updatefacultystatus(status, id);
            return ResponseEntity.ok("Faculty status updated successfully");
        }

        @DeleteMapping("/faculty/{id}")
        public ResponseEntity<String> deleteFaculty(@PathVariable int id) {
            adminService.deletefac(id);
            return ResponseEntity.ok("Faculty deleted successfully");
        }

        // ---------- STUDENT MANAGEMENT ----------
        @PostMapping("/student/register")
        public ResponseEntity<String> registerStudentAPI(@RequestBody Student student) {
            String msg = adminService.StudentRegistration(student);
            return ResponseEntity.ok(msg);
        }

        @PutMapping("/student/status/{id}")
        public ResponseEntity<String> updateStudentStatus(@PathVariable int id, @RequestParam String status) {
            adminService.updatestudentstatus(status, id);
            return ResponseEntity.ok("Student status updated successfully");
        }

        @DeleteMapping("/student/{id}")
        public ResponseEntity<String> deleteStudent(@PathVariable int id) {
            adminService.deletestu(id);
            return ResponseEntity.ok("Student deleted successfully");
        }
    }
}
