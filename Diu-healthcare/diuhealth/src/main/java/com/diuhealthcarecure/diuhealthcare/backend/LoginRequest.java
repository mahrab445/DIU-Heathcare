package com.diuhealthcarecure.diuhealthcare.backend;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
    private String profileType;
}