package com.projectnest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.projectnest.model.Admin;

import jakarta.transaction.Transactional;

@Repository
public interface AdminRepository extends JpaRepository<Admin, String> {

    @Query("SELECT a FROM Admin a WHERE a.username = ?1")
    Admin checkadminlogin(String uname);

    @Modifying
    @Transactional
    @Query("DELETE FROM Faculty f WHERE f.email = ?1")
    int deletefacByEmail(String email);

    @Modifying
    @Transactional
    @Query("DELETE FROM Student s WHERE s.email = ?1")
    int deletestuByEmail(String email);
}
