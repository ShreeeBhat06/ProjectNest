package com.projectnest.repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.data.repository.query.Param;

import com.projectnest.model.Faculty;

import jakarta.transaction.Transactional;

@Repository
public interface FacultyRepository extends JpaRepository<Faculty, Integer> {

    @Query("SELECT f FROM Faculty f WHERE f.email = ?1 AND f.password = ?2")
    Faculty checkfaclogin(String facemail, String facpwd);

    // @Modifying
    // @Transactional
    // @Query("UPDATE Faculty f SET f.status = ?1 WHERE f.id = ?2")
    // int updateFacultyStatus(String status, int fid);

    //  List<Faculty> findAll();

    Faculty findFirstByDepartment(String department);

    @Query("SELECT f FROM Faculty f WHERE f.email = :email")
    Faculty findByEmail(@Param("email") String email);
    
    @Query("SELECT f FROM Faculty f WHERE f.status = :status")
    List<Faculty> findByStatus(@Param("status") String status);

@Modifying
@Transactional
@Query("UPDATE Faculty f SET f.status = :status WHERE f.id = :id")
void updateFacultyStatus(@Param("status") String status, @Param("id") int id);


}
