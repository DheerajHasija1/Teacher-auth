package com.techerAuth.teacher_auth_api.DTO;

import lombok.Data;

@Data
public class UserRegistrationRequest {
    private String email;
    private String firstName;
    private String lastName;
    private String password;
    private String universityName;
    private String gender;
    private Integer yearJoined;
}
