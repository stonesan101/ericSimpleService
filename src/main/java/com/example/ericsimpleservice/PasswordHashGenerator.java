    package com.example.ericsimpleservice;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordHashGenerator {
    public static void main(String[] args) {
        PasswordEncoder encoder = new BCryptPasswordEncoder();
        String password = "admin123"; // Replace with the password you want to hash
        String hashedPassword = encoder.encode(password);
        System.out.println("Original password: " + password);
        System.out.println("Hashed password: " + hashedPassword);

        String adminUserPasswordHash = "$2a$10$peAIuuRloXXaFcvhc.fj/.Zvi5yR9NCCUlp0jH1mZpCpJnrwhAU82";
        System.out.println("Admin User Hashed password: " + adminUserPasswordHash);

        boolean matches = encoder.matches(password, adminUserPasswordHash);
        System.out.println("Password matches: " + matches);

        //$2a$10$peAIuuRloXXaFcvhc.fj/.Zvi5yR9NCCUlp0jH1mZpCpJnrwhAU82
    }
}
