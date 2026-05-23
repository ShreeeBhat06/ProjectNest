package com.projectnest.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.projectnest.model.Faculty;
import com.projectnest.repository.FacultyRepository;

@Service
public class FacultyServiceImpl implements FacultyService {

    @Autowired
    private FacultyRepository facultyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ---------- Faculty Authentication ----------
@Override
public Faculty checkfaclogin(String facemail, String facpwd) {
    if (facemail == null || facpwd == null || facemail.isBlank() || facpwd.isBlank()) {
        return null; // Safety: no empty inputs
    }

    Faculty faculty = facultyRepository.findByEmail(facemail.trim());
    if (faculty != null && passwordEncoder.matches(facpwd, faculty.getPassword())) {
        return faculty; //  Login success
    }

    return null; // Invalid credentials
}

    // ---------- Faculty Profile Management ----------
    @Override
public String updateFacultyProfile(Faculty faculty) {
    Optional<Faculty> optionalFaculty = facultyRepository.findById(faculty.getId());

    if (optionalFaculty.isPresent()) {
        Faculty existingFaculty = optionalFaculty.get();

        // Update editable fields safely
        existingFaculty.setName(faculty.getName() != null ? faculty.getName().trim() : existingFaculty.getName());
        existingFaculty.setGender(faculty.getGender());
        existingFaculty.setDateofbirth(faculty.getDateofbirth());
        existingFaculty.setDepartment(faculty.getDepartment());
        existingFaculty.setLocation(faculty.getLocation() != null ? faculty.getLocation().trim() : existingFaculty.getLocation());
        existingFaculty.setContact(faculty.getContact());

        //  Update password only if a new one was entered
        if (faculty.getPassword() != null && !faculty.getPassword().isBlank()) {
            existingFaculty.setPassword(passwordEncoder.encode(faculty.getPassword()));
        }

        // Save updated faculty
        facultyRepository.save(existingFaculty);

        // Optional logging (use @Slf4j or LoggerFactory)
        System.out.println(" Faculty updated successfully with ID: " + faculty.getId());

        return "Faculty Updated Successfully";
    }

    return "Faculty Not Found";
}


    @Override
    public Faculty displayFacultybyID(int fid) {
        return facultyRepository.findById(fid).orElse(null);
    }

    @Override
    public Faculty getFacultyById(int id) {
        return facultyRepository.findById(id).orElse(null);
    }

    // ---------- Faculty Retrieval ----------
    @Override
    public List<Faculty> getAllFaculties() {
        return facultyRepository.findAll();
    }

   @Override
public String registerFaculty(Faculty faculty) {
    // Check if email already exists
    if (facultyRepository.findByEmail(faculty.getEmail()) != null) {
        return "Email already registered!";
    }

    // Encode password before saving
    if (faculty.getPassword() != null && !faculty.getPassword().isBlank()) {
        faculty.setPassword(passwordEncoder.encode(faculty.getPassword()));
    } else {
        return "Password cannot be empty!";
    }

    // Default new faculty status
    faculty.setStatus("Pending");  // or "pending", depending on your usage

    // Save to DB
    facultyRepository.save(faculty);
    return "Faculty Registered Successfully. Awaiting admin approval.";
}

  @Override
public String deleteFacultyById(int id) {
    if (facultyRepository.existsById(id)) {
        facultyRepository.deleteById(id);
        return "Faculty Deleted Successfully";
    }
    return "Faculty Not Found";
}
@Override
public List<Faculty> viewAllFaculty() {
    return facultyRepository.findAll();
}

}
