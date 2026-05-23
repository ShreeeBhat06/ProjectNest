package com.projectnest.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.projectnest.model.Faculty;
import com.projectnest.model.Project;
import com.projectnest.repository.FacultyRepository;
import com.projectnest.repository.ProjectRepository;

@Service
public class ProjectServiceImpl implements ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    @Autowired
    private FacultyRepository facultyRepository;

    @Override
    public String addProject(Project project) {
        projectRepository.save(project);
        return "Project added successfully!";
    }

    @Override
    public List<Project> viewAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public Project viewProjectById(int projectId) {
        return projectRepository.findById(projectId).orElse(null);
    }

    @Override
    public List<Project> viewProjectsByStudentId(int studentId) {
        return projectRepository.findByStudentId(studentId);
    }

    @Override
    public Project viewProjectByProjectNumber(String projectNumber) {
        return projectRepository.findByProjectNumber(projectNumber);
    }

    @Override
    public List<Project> viewProjectsByName(String name) {
        return projectRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public List<Project> findProjectsByFaculty(Faculty faculty) {
        return projectRepository.findByFaculty(faculty);
    }

    @Override
    public Project getProjectById(int id) {
        return projectRepository.findById(id).orElse(null);
    }

    @Override
    public List<Project> getAllProjects() {
        return projectRepository.findAll();
    }

    @Override
    public void assignFacultyToProject(int projectId, int facultyId) {
        Project project = projectRepository.findById(projectId).orElse(null);
        Faculty faculty = facultyRepository.findById(facultyId).orElse(null);

        if (project != null && faculty != null) {
            project.setFaculty(faculty);
            projectRepository.save(project);
        }
    }

    @Override
    public void updateFeedback(int projectId, String feedback) {
        Project project = projectRepository.findById(projectId).orElse(null);
        if (project != null) {
            project.setFeedback(feedback);
            projectRepository.save(project);
        }
    }
}
