package com.projectnest.controller;

import java.util.List;

import com.projectnest.model.Faculty;
import com.projectnest.model.Project;
import com.projectnest.service.FacultyService;
import com.projectnest.service.ProjectService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AdminProjectController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private FacultyService facultyService;

    @GetMapping("/admin/projects")
    public String viewAllProjects(Model model) {
        List<Project> projects = projectService.getAllProjects();
        List<Faculty> facultyList = facultyService.viewAllFaculty(); // adjust to your method name
        model.addAttribute("projects", projects);
        model.addAttribute("facultyList", facultyList);
        return "project-view"; // matches your admin template
    }

    // show a simple assign page or do direct assignment via form
    @PostMapping("/admin/assign-faculty")
    public String assignFaculty(@RequestParam("projectId") int projectId,
                                @RequestParam("facultyId") int facultyId) {
        projectService.assignFacultyToProject(projectId, facultyId);
        return "redirect:/admin/projects?success=assigned";
    }

    // Download project file (admin)
    @GetMapping("/admin/download/{id}")
    public ResponseEntity<byte[]> downloadProjectFile(@PathVariable int id) {
        Project project = projectService.getProjectById(id);
        if (project == null || project.getFile() == null) {
            return ResponseEntity.notFound().build();
        }
        byte[] data = project.getFile();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"project-" + project.getProjectNumber() + ".bin\"")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(data);
    }
}
