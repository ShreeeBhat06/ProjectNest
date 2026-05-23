package com.projectnest.utility;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGenerator {
    public static void main(String[] args) {
        // Create encoder instance
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // Define your raw password
        String rawPassword = "admin123";

        // Generate the hashed password
        String hashedPassword = encoder.encode(rawPassword);

        // Print the result
        System.out.println("Hashed password: " + hashedPassword);
    }
}
