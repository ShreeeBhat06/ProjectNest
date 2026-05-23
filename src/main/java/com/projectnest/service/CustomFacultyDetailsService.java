package com.projectnest.service;

import org.springframework.security.core.userdetails.User;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomFacultyDetailsService implements UserDetailsService {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        try {
            System.out.println("Faculty login attempt: " + email);
            String sql = "SELECT fac_email, fac_password FROM faculty_table WHERE fac_email = ?";
            return jdbcTemplate.queryForObject(
                    sql,
                    new Object[]{email},
                    (rs, rowNum) -> User.withUsername(rs.getString("fac_email"))
                            .password(rs.getString("fac_password"))
                            .roles("FACULTY")
                            .build()
            );
        } catch (EmptyResultDataAccessException e) {
            throw new UsernameNotFoundException("Faculty not found: " + email);
        }
    }
}


