package com.example.ericsimpleservice.dto;

public record LoginResponse(String message, String username, String token, String tokenType) {
}