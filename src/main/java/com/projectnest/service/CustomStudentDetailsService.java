package com.projectnest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomStudentDetailsService implements UserDetailsService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try {
            System.out.println("Student login attempt: " + email);
            String sql = "SELECT stu_email, stu_password FROM student_table WHERE stu_email = ?";
            return jdbcTemplate.queryForObject(
                    sql,
                    new Object[]{email},
                    (rs, rowNum) -> User.withUsername(rs.getString("stu_email"))
                            .password(rs.getString("stu_password"))
                            .roles("STUDENT")
                            .build()
            );
        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Student not found: " + email);
        }
    }
}
