package com.projectnest.service;

import com.projectnest.model.Faculty;
import com.projectnest.model.Project;
import com.projectnest.repository.ProjectRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceTest {

    @Mock
    private ProjectRepository projectRepository;

    @InjectMocks
    private ProjectServiceImpl projectService;

    // ---------- Test addProject ----------
    @Test
    void whenAddProject_thenProjectShouldBeSaved() {
        Project project = new Project();
        project.setName("Test Project");

        when(projectRepository.save(any(Project.class))).thenReturn(project);

        String result = projectService.addProject(project);

        assertEquals("Project added successfully!", result);
        verify(projectRepository, times(1)).save(project);
    }

    // ---------- Test viewAllProjects ----------
    @Test
    void whenViewAllProjects_thenReturnList() {
        Project p1 = new Project();
        p1.setName("Project 1");
        Project p2 = new Project();
        p2.setName("Project 2");

        when(projectRepository.findAll()).thenReturn(Arrays.asList(p1, p2));

        List<Project> projects = projectService.viewAllProjects();

        assertEquals(2, projects.size());
        assertEquals("Project 1", projects.get(0).getName());
    }

    // ---------- Test viewProjectById ----------
    @Test
    void whenViewProjectById_thenReturnProject() {
        Project project = new Project();
        project.setId(1);
        project.setName("Test Project");

        when(projectRepository.findById(1)).thenReturn(Optional.of(project));

        Project result = projectService.viewProjectById(1);

        assertNotNull(result);
        assertEquals("Test Project", result.getName());
    }

    // ---------- Test viewProjectsByStudentId ----------
    @Test
    void whenViewProjectsByStudentId_thenReturnProjects() {
        Project project = new Project();
        project.setName("Student Project");

        when(projectRepository.findByStudentId(101)).thenReturn(Arrays.asList(project));

        List<Project> result = projectService.viewProjectsByStudentId(101);

        assertEquals(1, result.size());
        assertEquals("Student Project", result.get(0).getName());
    }

    // ---------- Test findProjectsByFaculty ----------
    @Test
    void whenFindProjectsByFaculty_thenReturnProjects() {
        Faculty faculty = new Faculty();
        faculty.setId(1);

        Project project = new Project();
        project.setName("Faculty Project");

        when(projectRepository.findByFaculty(faculty)).thenReturn(Arrays.asList(project));

        List<Project> result = projectService.findProjectsByFaculty(faculty);

        assertEquals(1, result.size());
        assertEquals("Faculty Project", result.get(0).getName());
    }
}
