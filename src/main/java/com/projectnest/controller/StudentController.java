package com.projectnest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.projectnest.model.Faculty;
import com.projectnest.model.Portfolio;
import com.projectnest.model.Project;
import com.projectnest.model.Student;
import com.projectnest.repository.ProjectRepository;
import com.projectnest.service.FacultyService;
import com.projectnest.service.PortfolioService;
import com.projectnest.service.ProjectService;
import com.projectnest.service.StudentService;

import java.util.Arrays;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private ProjectService projectService;
    @Autowired
    private FacultyService facultyService;
    @Autowired
    private ProjectRepository projectRepository;
    @Autowired
    private PortfolioService portfolioService;

    // ---------------- Student Login ----------------
    @GetMapping("/studentlogin")
    public String showStudentLoginPage() {
        return "student-login"; // name of your HTML file
    }

    @PostMapping("/checkstulogin")
    public String validateStudent(@RequestParam("email") String email,
            @RequestParam("password") String password,
            HttpSession session,
            RedirectAttributes redirectAttributes) {

        Student student = studentService.checkStudentLogin(email, password);

        if (student != null) {
            if (!student.getStatus().equalsIgnoreCase("Accepted")) {
                redirectAttributes.addFlashAttribute("error",
                        "Admin approval required before login!");
                return "redirect:/student-login"; // ✅ Correct login page
            }

            session.setAttribute("student", student);
            return "redirect:/student-home"; // ✅ Correct student home page
        }

        redirectAttributes.addFlashAttribute("error",
                "Invalid Email or Password!");
        return "redirect:/student-login"; // ✅ Correct login page
    }

    @GetMapping("/student-home")
    public String showStudentHome(HttpSession session, Model model) {
        Student student = (Student) session.getAttribute("student");
        if (student == null) {
            return "redirect:/student-login"; // not logged in
        }
        model.addAttribute("student", student);
        return "student-home";
    }

    @GetMapping("/studentlogout")
    public ModelAndView stulogout(HttpServletRequest request) {
        HttpSession session = request.getSession();
        session.removeAttribute("student");
        return new ModelAndView("student-login");
    }

    @GetMapping("/studentsessionexpiry")
    public ModelAndView stusessionexpiry() {
        return new ModelAndView("session-expired");
    }

    // ---------------- Student Profile ----------------
    @GetMapping("/student-profile")
    public ModelAndView viewStudentProfile(HttpSession session) {
        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return new ModelAndView("redirect:/student-login");
        }

        ModelAndView mv = new ModelAndView("student-profile");
        mv.addObject("student", student);
        return mv;
    }

    @GetMapping("/student-update")
    public ModelAndView updateStudent() {
        return new ModelAndView("student-update");
    }

    @PostMapping("/updatestuprofile")
    public ModelAndView updateStudentProfile(HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        try {
            int id = Integer.parseInt(request.getParameter("sid"));
            String name = request.getParameter("sname");
            String gender = request.getParameter("sgender");
            String dob = request.getParameter("sdob");
            String dept = request.getParameter("sdept");
            String password = request.getParameter("spwd");
            String location = request.getParameter("slocation");
            String contact = request.getParameter("scontact");

            Student stu = new Student();
            stu.setId(id);
            stu.setName(name);
            stu.setGender(gender);
            stu.setDepartment(dept);
            stu.setDateofbirth(dob);
            stu.setPassword(password);
            stu.setLocation(location);
            stu.setContact(contact);

            String msg = studentService.updateStudentProfile(stu);

            Student s = studentService.displayStudentbyID(id);
            HttpSession session = request.getSession();
            session.setAttribute("student", s);

            mv.setViewName("registration-success");
            mv.addObject("message", msg);

        } catch (Exception e) {
            mv.setViewName("error");
            mv.addObject("message", e.getMessage());
        }
        return mv;
    }

    // ---------------- Projects ----------------
    @GetMapping("/addproject")
    public ModelAndView addProjectForm(HttpSession session) {

        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return new ModelAndView("redirect:/student-login");
        }

        List<Faculty> faculties = facultyService.getAllFaculties();
        ModelAndView mv = new ModelAndView("uploadproject");
        mv.addObject("faculties", faculties);
        mv.addObject("student", student);
        return mv;
    }

    @GetMapping("/uploadproject")
    public ModelAndView showUploadProjectPage(HttpSession session) {
        Student student = (Student) session.getAttribute("student");

        if (student == null) {
            return new ModelAndView("redirect:/student-login");
        }

        ModelAndView mv = new ModelAndView("uploadproject");
        mv.addObject("student", student);
        return mv;
    }

   @PostMapping("/uploadproject")
public ModelAndView uploadProject(HttpServletRequest request,
        @RequestParam("projectnumber") String projectNumber,
        @RequestParam("projectname") String projectName,
        @RequestParam("projectdescription") String projectDescription,
        @RequestParam("department") String department,
        @RequestParam("file") MultipartFile file,
        RedirectAttributes redirectAttributes) {

    HttpSession session = request.getSession();
    Student student = (Student) session.getAttribute("student");

    if (student == null) {
        redirectAttributes.addFlashAttribute("errorMessage", "You must be logged in!");
        return new ModelAndView("redirect:/student-login");
    }

    try {
        List<String> allowedTypes = Arrays.asList(
                "application/pdf",
                "application/zip",
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document",
                "application/vnd.openxmlformats-officedocument.presentationml.presentation"
        );

        if (!allowedTypes.contains(file.getContentType())) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Only PDF, ZIP, DOCX, PPTX formats allowed!");
            return new ModelAndView("redirect:/uploadproject");
        }

        byte[] fileBytes = file.getBytes();

        Project project = new Project();
        project.setProjectNumber(projectNumber);
        project.setName(projectName);
        project.setDescription(projectDescription);
        project.setDepartment(department); // ✅ added
        project.setStudent(student);
        project.setFile(fileBytes);
        project.setStatus("PENDING");

        projectService.addProject(project);

        redirectAttributes.addFlashAttribute("successMessage",
                "Project uploaded successfully!");
        return new ModelAndView("redirect:/uploadproject");

    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("errorMessage",
                "Upload failed! " + e.getMessage());
        return new ModelAndView("redirect:/uploadproject");
    }
}

    @GetMapping("/myprojects")
    public ModelAndView viewMyProjects(HttpServletRequest request) {
        HttpSession session = request.getSession();
        Student stu = (Student) session.getAttribute("student");

        List<Project> projectlist = projectService.viewProjectsByStudentId(stu.getId());
        ModelAndView mv = new ModelAndView("myprojects");
        mv.addObject("projectlist", projectlist);
        return mv;
    }

    @GetMapping("/download-project/{id}")
public ResponseEntity<byte[]> downloadProject(@PathVariable int id) {
    Project project = projectService.getProjectById(id);

    return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=project_" + id + ".pdf")
            .body(project.getFile());
}
   
    // @PostMapping("/submitfeedback")
    // public String submitFeedback(@RequestParam Long projectId,
    //         @RequestParam String feedbackText) {
    //     Project project = projectRepository.findProjectById(projectId);
    //     if (project != null) {
    //         project.setFeedback(feedbackText);
    //         projectRepository.save(project);
    //         return "redirect:/projects-view";
    //     } else {
    //         return "redirect:/error";
    //     }
    // }

    // ---------------- Portfolio ----------------
    @GetMapping("/addportfolio")
public ModelAndView addportfolio(HttpSession session) {

    Student student = (Student) session.getAttribute("student");

    if (student == null) {
        //  If not logged in → go to login page
        return new ModelAndView("redirect:/student-login");
    }

    // Load uploadportfolio.html page and send student details
    ModelAndView mv = new ModelAndView("uploadportfolio");
    mv.addObject("student", student);

    return mv;
}

  @PostMapping("/insertportfolio")
public String insertPortfolio(HttpSession session,
                              @RequestParam("skills") String skills,
                              @RequestParam("role") String role,
                              @RequestParam("file") MultipartFile file,
                              RedirectAttributes redirectAttributes) {

    try {
        Student student = (Student) session.getAttribute("student");
        if (student == null) {
            redirectAttributes.addFlashAttribute("error", "Login required!");
            return "redirect:/student-login";
        }

        // ✅ Check if portfolio already exists
        Portfolio existingPortfolio = portfolioService.getPortfolioByStudentId(student.getId());

        if (existingPortfolio == null) {
            // 🔹 Create NEW Portfolio
            existingPortfolio = new Portfolio();
            existingPortfolio.setStudent(student);
        }

        // Update fields
        existingPortfolio.setSkills(skills);
        existingPortfolio.setRole(role);

        if (!file.isEmpty()) {
            existingPortfolio.setFile(new javax.sql.rowset.serial.SerialBlob(file.getBytes()));
        }

        String msg = portfolioService.addPortfolio(existingPortfolio); // Save (insert or update)
        redirectAttributes.addFlashAttribute("success", "Portfolio saved successfully!");
        return "redirect:/myportfolio";

    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error", "Upload failed: " + e.getMessage());
        return "redirect:/addportfolio";
    }
}

    @GetMapping("/myportfolio")
public ModelAndView viewMyPortfolio(HttpSession session) {
    Student student = (Student) session.getAttribute("student");
    if (student == null) {
        return new ModelAndView("redirect:/student-login");
    }
    List<Portfolio> portfolios = portfolioService.findByStudentId(student.getId()); // or your method name
    ModelAndView mv = new ModelAndView("myportfolio");
    mv.addObject("portfoliolist", portfolios);
    return mv;
}

    @GetMapping("/displayfile")
    public ResponseEntity<byte[]> displayFile(@RequestParam int id) throws Exception {
        Portfolio portfolio = portfolioService.getPortfolioById(id);

        if (portfolio != null && portfolio.getFile() != null) {
            byte[] fileBytes = portfolio.getFile().getBytes(1, (int) portfolio.getFile().length());

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .body(fileBytes);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping("/deleteportfolio")
public String deletePortfolio(@RequestParam("id") int id, RedirectAttributes ra) {
    String msg = portfolioService.deletePortfolioById(id); // implement in service
    ra.addFlashAttribute("message", msg);
    return "redirect:/myportfolio";
}

    @GetMapping("/portfolios-view")
    public ModelAndView viewallportfolios() {
        List<Portfolio> portfoliolist = portfolioService.ViewAllPortfolios();
        ModelAndView mv = new ModelAndView("portfolios-view");
        mv.addObject("portfoliolist", portfoliolist);
        return mv;
    }

    // Show edit form
@GetMapping("/editportfolio")
public ModelAndView editPortfolio(@RequestParam("id") int id, HttpSession session, RedirectAttributes redirectAttributes) {
    Student student = (Student) session.getAttribute("student");
    if (student == null) {
        redirectAttributes.addFlashAttribute("error", "Please log in first.");
        return new ModelAndView("redirect:/student-login");
    }

    Portfolio p = portfolioService.getPortfolioById(id);
    if (p == null) {
        redirectAttributes.addFlashAttribute("error", "Portfolio not found.");
        return new ModelAndView("redirect:/myportfolio");
    }

    if (p.getStudent() == null || p.getStudent().getId() != student.getId()) {
        redirectAttributes.addFlashAttribute("error", "You are not authorized to edit this portfolio.");
        return new ModelAndView("redirect:/myportfolio");
    }

    ModelAndView mv = new ModelAndView("edit-portfolio"); // the template we'll add
    mv.addObject("portfolio", p);
    return mv;
}

// Handle update (file optional)
@PostMapping("/updateportfolio")
public String updatePortfolio(
        @RequestParam("id") int id,
        @RequestParam("role") String role,
        @RequestParam("skills") String skills,
        @RequestParam(value = "file", required = false) MultipartFile file,
        HttpSession session,
        RedirectAttributes redirectAttributes) {

    Student student = (Student) session.getAttribute("student");
    if (student == null) {
        redirectAttributes.addFlashAttribute("error", "Please log in first.");
        return "redirect:/student-login";
    }

    Portfolio existing = portfolioService.getPortfolioById(id);
    if (existing == null) {
        redirectAttributes.addFlashAttribute("error", "Portfolio not found.");
        return "redirect:/myportfolio";
    }

    if (existing.getStudent() == null || existing.getStudent().getId() != student.getId()) {
        redirectAttributes.addFlashAttribute("error", "Unauthorized.");
        return "redirect:/myportfolio";
    }

    try {
        // create a small DTO Portfolio object to pass new values
        Portfolio update = new Portfolio();
        update.setId(id);
        update.setRole(role);
        update.setSkills(skills);
        // service will keep old file if MultipartFile is null/empty
        String msg = portfolioService.updatePortfolio(update, file);
        redirectAttributes.addFlashAttribute("success", msg);
    } catch (Exception e) {
        redirectAttributes.addFlashAttribute("error", "Update failed: " + e.getMessage());
    }

    return "redirect:/myportfolio";
}


}
