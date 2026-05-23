package com.projectnest.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
	public class CustomAdminDetailsService implements UserDetailsService {

	    @Autowired
	    private JdbcTemplate jdbcTemplate;

	    @Override
	    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

	        try {
				String sql = "SELECT admin_username, admin_password, role FROM admin_table WHERE admin_username = ?";
return jdbcTemplate.queryForObject(
    sql,
    new Object[]{username},
    (rs, rowNum) -> User.withUsername(rs.getString("admin_username"))
        .password(rs.getString("admin_password"))
        .roles(rs.getString("role"))
        .build()
);
	        } catch (EmptyResultDataAccessException e) {
	            throw new UsernameNotFoundException("User not found: " + username);
	        }
	    }
		 

	}


