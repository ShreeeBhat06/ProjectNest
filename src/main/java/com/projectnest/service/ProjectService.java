package com.projectnest.service;

import java.util.List;
import com.projectnest.model.Faculty;
import com.projectnest.model.Project;

public interface ProjectService {

    String addProject(Project project);

    List<Project> viewAllProjects();
    Project viewProjectById(int projectId);
    List<Project> viewProjectsByStudentId(int studentId);
    Project viewProjectByProjectNumber(String projectNumber);
    List<Project> viewProjectsByName(String name);
    List<Project> findProjectsByFaculty(Faculty faculty);

    // helpers used by controllers
    Project getProjectById(int id);
    List<Project> getAllProjects();

    // admin / faculty actions
    void assignFacultyToProject(int projectId, int facultyId);
    void updateFeedback(int projectId, String feedback);
}
