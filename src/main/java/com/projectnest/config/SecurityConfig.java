package com.projectnest.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.projectnest.service.CustomAdminDetailsService;
import com.projectnest.service.CustomFacultyDetailsService;
import com.projectnest.service.CustomStudentDetailsService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private CustomAdminDetailsService adminService;

    @Autowired
    private CustomFacultyDetailsService facultyService;

    @Autowired
    private CustomStudentDetailsService studentService;

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // ------------------ ADMIN CHAIN ------------------
    @Bean
    @Order(1)
    SecurityFilterChain adminChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/admin/**", "/adminlogin")
            .authenticationProvider(adminAuthProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/adminlogin", "/css/**", "/js/**", "/images/**").permitAll()
                .anyRequest().hasRole("ADMIN")
            )
            .formLogin(form -> form
                .loginPage("/adminlogin")
                .loginProcessingUrl("/adminlogin")
                .defaultSuccessUrl("/adminhome", true)
                .failureUrl("/adminlogin?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/adminlogin?logout=true")
            )
            .csrf(csrf -> csrf.disable());
        return http.build();
    }

    @Bean
    DaoAuthenticationProvider adminAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(adminService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // ------------------ FACULTY CHAIN ------------------
    @Bean
    @Order(2)
    SecurityFilterChain facultyChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/fac/**", "/facultylogin", "/facreg")
            .authenticationProvider(facultyAuthProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/facultylogin","/facreg", "/css/**", "/js/**", "/images/**").permitAll()
                .anyRequest().hasRole("FACULTY")
            )
            .formLogin(form -> form
                .loginPage("/facultylogin")
                .loginProcessingUrl("/facultylogin")
                   .usernameParameter("admin_username")  // match HTML input name
                   .passwordParameter("admin_password")  // match HTML input name
                .defaultSuccessUrl("/fac/dashboard", true)
                .failureUrl("/facultylogin?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/logout")
                .logoutSuccessUrl("/facultylogin?logout=true")
            )
            .csrf(csrf -> csrf.disable());
        return http.build();
    }

    @Bean
    DaoAuthenticationProvider facultyAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(facultyService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }

    // ------------------ STUDENT CHAIN ------------------
    @Bean
    @Order(3)
    SecurityFilterChain studentChain(HttpSecurity http) throws Exception {
        http
            .securityMatcher("/stu/**", "/student-login")
            .authenticationProvider(studentAuthProvider())
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/student-login", "/css/**", "/js/**", "/images/**").permitAll()
                .anyRequest().hasRole("STUDENT")
            )
            .formLogin(form -> form
                .loginPage("/student-login")
                .loginProcessingUrl("/student-login")
                .defaultSuccessUrl("/stu/student-home", true)
                .failureUrl("/student-login?error=true")
                .permitAll()
            )
            .logout(logout -> logout
                .logoutUrl("/stu/logout")
                .logoutSuccessUrl("/student-login?logout=true")
                .invalidateHttpSession(true)
            .clearAuthentication(true)
            .permitAll()
            )
            .csrf(csrf -> csrf.disable());
        return http.build();
    }

    @Bean
    DaoAuthenticationProvider studentAuthProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setUserDetailsService(studentService);
        provider.setPasswordEncoder(passwordEncoder());
        return provider;
    }
}
