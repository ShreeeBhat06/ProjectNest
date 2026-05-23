package com.projectnest.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.projectnest.model.Project;
import com.projectnest.model.Faculty;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Integer> {
    List<Project> findByStudentId(int studentId);
    List<Project> findByFaculty(Faculty faculty);
    Project findByProjectNumber(String projectNumber);
    List<Project> findByNameContainingIgnoreCase(String name);

}


