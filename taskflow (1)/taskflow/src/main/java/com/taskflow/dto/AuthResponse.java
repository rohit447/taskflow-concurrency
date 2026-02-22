package com.taskflow.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Response DTO for auth APIs
 */
@Getter
@AllArgsConstructor
public class AuthResponse {
    private String message;
    private String token;

}
