package com.projectnest;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
String rawPassword = "admin123"; // The password you want
String hash = encoder.encode(rawPassword);
System.out.println(hash);
}
}
