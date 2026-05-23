package com.projectnest.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.projectnest.model.Faculty;
import com.projectnest.model.Project;
import com.projectnest.service.FacultyService;
import com.projectnest.service.ProjectService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class FacultyController {

    @Autowired
    private FacultyService facultyService;

    @Autowired
    private ProjectService projectService;

    // ---------------- Home ----------------
    @GetMapping("/")
    public ModelAndView home() {
        return new ModelAndView("about");
    }

    // ---------------- Faculty Login ----------------
    @GetMapping("/facultylogin")
    public ModelAndView faclogin() {
        return new ModelAndView("facultylogin");
    }

    @PostMapping("/checkfacultylogin")
    public ModelAndView checkFacultyLogin(
            @RequestParam("femail") String femail,
            @RequestParam("fpwd") String fpwd,
            HttpSession session) {

        Faculty fac = facultyService.checkfaclogin(femail, fpwd);
        ModelAndView mv = new ModelAndView();

        if (fac != null) {
            if ("accepted".equalsIgnoreCase(fac.getStatus())) {
                session.setAttribute("faculty", fac);
                mv.setViewName("redirect:/facultyhome");
            } else {
                mv.setViewName("facultylogin");
                mv.addObject("message", "Your account is not yet accepted. Please contact admin.");
            }
        } else {
            mv.setViewName("facultylogin");
            mv.addObject("message", "Invalid email or password.");
        }
        return mv;
    }

    // ---------------- Faculty Home ----------------
    @GetMapping("/facultyhome")
    public ModelAndView facultyHome(HttpSession session) {
        Faculty faculty = (Faculty) session.getAttribute("faculty");
        ModelAndView mv = new ModelAndView();

        if (faculty == null) {
            mv.setViewName("redirect:/facultylogin");
        } else {
            mv.setViewName("facultyhome");
            mv.addObject("faculty", faculty);
            mv.addObject("facultyName", faculty.getName()); 

        }
        return mv;
    }

    // ---------------- Faculty Logout ----------------
    @GetMapping("/facultylogout")
    public String faclogout(HttpSession session) {
        session.invalidate();
        return "redirect:/facultylogin";
    }

    // ---------------- Faculty Session Expiry ----------------
    @GetMapping("/facultysessionexpiry")
    public ModelAndView facsessionexpiry() {
        return new ModelAndView("session-expired");
    }

    // ---------------- Faculty Profile ----------------
    @GetMapping("/facprofile")
    public ModelAndView facprofile(HttpSession session) {
        Faculty fac = (Faculty) session.getAttribute("faculty");
        ModelAndView mv = new ModelAndView();

        if (fac == null) {
            mv.setViewName("redirect:/facultylogin");
        } else {
            mv.setViewName("facprofile"); // ✅ matches facprofile.html
            mv.addObject("faculty", fac);
        }
        return mv;
    }

    // ---------------- Update Faculty Profile ----------------
    @GetMapping("/updatefac")
    public ModelAndView updatefac(HttpSession session) {
        Faculty fac = (Faculty) session.getAttribute("faculty");
        ModelAndView mv = new ModelAndView();

        if (fac == null) {
            mv.setViewName("redirect:/facultylogin");
        } else {
            mv.setViewName("faculty-update"); // ✅ matches faculty-update.html
            mv.addObject("faculty", fac);
        }
        return mv;
    }

    @PostMapping("/updatefacprofile")
    public ModelAndView updatefacprofile(HttpServletRequest request) {
        ModelAndView mv = new ModelAndView();
        try {
            int id = Integer.parseInt(request.getParameter("fid"));
            String name = request.getParameter("fname");
            String gender = request.getParameter("fgender");
            String dob = request.getParameter("fdob");
            String dept = request.getParameter("fdept");
            String password = request.getParameter("fpwd");
            String location = request.getParameter("flocation");
            String contact = request.getParameter("fcontact");

            Faculty fac = new Faculty();
            fac.setId(id);
            fac.setName(name);
            fac.setGender(gender);
            fac.setDepartment(dept);
            fac.setDateofbirth(dob);
            fac.setPassword(password);
            fac.setLocation(location);
            fac.setContact(contact);

            String msg = facultyService.updateFacultyProfile(fac);

            Faculty updated = facultyService.displayFacultybyID(id);
            HttpSession session = request.getSession();
            session.setAttribute("faculty", updated);

            mv.setViewName("registration-success"); // ✅ matches registration-success.html
            mv.addObject("message", msg);

        } catch (Exception e) {
            mv.setViewName("error"); // ✅ matches error.html
            mv.addObject("message", e.getMessage());
        }
        return mv;
    }

    // ---------------- View All Projects ----------------
    @GetMapping("/viewallprojects")
    public ModelAndView viewAllProjects(HttpSession session) {
        Faculty faculty = (Faculty) session.getAttribute("faculty");
        ModelAndView mv = new ModelAndView();

        if (faculty != null) {
            List<Project> projects = projectService.findProjectsByFaculty(faculty);
            mv.setViewName("faculty-projects-view"); // ✅ matches projects-view.html
            mv.addObject("projects", projects);
        } else {
            mv.setViewName("redirect:/facultylogin");
        }
        return mv;
    }

    // ---------------- View All Portfolios ----------------
    @GetMapping("/viewallportfolios")
    public ModelAndView viewAllPortfolios(HttpSession session) {
        Faculty faculty = (Faculty) session.getAttribute("faculty");
        ModelAndView mv = new ModelAndView();

        if (faculty == null) {
            mv.setViewName("redirect:/facultylogin");
        } else {
            mv.setViewName("portfolios-view"); // ✅ matches portfolios-view.html
        }
        return mv;
    }
}
