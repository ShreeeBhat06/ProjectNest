package com.projectnest.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.projectnest.model.Portfolio;

@Repository
public interface PortfolioRepository extends JpaRepository<Portfolio, Integer> {
   @Query("SELECT p FROM Portfolio p WHERE p.student.id = :id")
    List<Portfolio> findByStudentId(@Param("id") int id);

    @Query("SELECT p FROM Portfolio p WHERE p.id = :id")
    Portfolio findPortfolioById(@Param("id") int id);
}

