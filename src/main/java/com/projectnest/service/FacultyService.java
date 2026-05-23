package com.projectnest.service;

import java.util.List;

import com.projectnest.model.Faculty;

public interface FacultyService {
     
    public String registerFaculty(Faculty fac);
    // ---------- Faculty Authentication ----------
    Faculty checkfaclogin(String facemail, String facpwd);

    // ---------- Faculty Profile Management ----------
    String updateFacultyProfile(Faculty faculty);
    Faculty displayFacultybyID(int fid);
    Faculty getFacultyById(int id);

    String deleteFacultyById(int id);

    // ---------- Faculty Retrieval ----------
    List<Faculty> getAllFaculties();
    public List<Faculty> viewAllFaculty();
}
