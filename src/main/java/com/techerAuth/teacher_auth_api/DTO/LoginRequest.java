package com.techerAuth.teacher_auth_api.DTO;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;
    private String password;
}
