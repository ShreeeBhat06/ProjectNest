package com.projectnest.controller;

import java.util.List;

import com.projectnest.model.Faculty;
import com.projectnest.model.Project;
import com.projectnest.service.ProjectService;

import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class FacultyProjectController {

    @Autowired
    private ProjectService projectService;

    // Faculty sees projects assigned to them
    @GetMapping("/faculty/projects")
    public String viewAssignedProjects(HttpSession session, Model model) {
        Faculty faculty = (Faculty) session.getAttribute("faculty");
        if (faculty == null) {
            return "redirect:/facultylogin";
        }

        List<Project> projects = projectService.findProjectsByFaculty(faculty);
        model.addAttribute("projects", projects);
        return "faculty-projects-view";
    }

    // Faculty submits feedback
    @PostMapping("/faculty/submit-feedback")
    public String submitFeedback(@RequestParam("projectId") int projectId,
                                 @RequestParam("feedback") String feedbackText) {
        projectService.updateFeedback(projectId, feedbackText);
        return "redirect:/faculty/projects?success=feedback";
    }

    // Download for faculty (same as admin download if needed)
    @GetMapping("/faculty/download/{id}")
    public ResponseEntity<byte[]> downloadProjectFileForFaculty(@PathVariable int id, HttpSession session) {
        Faculty faculty = (Faculty) session.getAttribute("faculty");
        Project project = projectService.getProjectById(id);
        if (faculty == null || project == null) {
            return ResponseEntity.notFound().build();
        }
        // Optionally verify faculty is assigned or allowed to download
        byte[] data = project.getFile();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=\"project-" + project.getProjectNumber() + ".bin\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }
}
