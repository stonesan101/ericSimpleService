package com.example.ericsimpleservice.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordServiceTest {

    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    private PasswordService passwordService = new PasswordService(passwordEncoder);

    @Test
    public void testHashPassword() {
        String password = "password123";
        String hashedPassword = passwordService.hashPassword(password);

        assertNotEquals(password, hashedPassword);
    }

    @Test
    void shouldVerifyPassword() {
        String password = "password123";
        String hashedPassword = passwordService.hashPassword(password);

        assertTrue(passwordService.verifyPassword(password, hashedPassword));
    }

    @Test
    void shouldNotVerifyIncorrectPassword() {
        String password = "password123";
        String hashedPassword = passwordService.hashPassword(password);

        assertFalse(passwordService.verifyPassword("wrongPassword", hashedPassword));
    }
}