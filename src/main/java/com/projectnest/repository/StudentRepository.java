package com.projectnest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.projectnest.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @Query("SELECT s FROM Student s WHERE s.email = ?1 AND s.password = ?2")
    Student checkstulogin(String stuemail, String stupwd);

   @Query("SELECT s FROM Student s WHERE s.status = :status")
List<Student> findByStatus(@Param("status") String status);

@Modifying
@Transactional
@Query("update Student s set s.status = :status where s.id = :sid")
void updateStudentStatus(@Param("status") String status, @Param("sid") int sid);


    @Query("SELECT s FROM Student s WHERE s.email = :email")
    Student findByEmail(@Param("email") String email);
}
