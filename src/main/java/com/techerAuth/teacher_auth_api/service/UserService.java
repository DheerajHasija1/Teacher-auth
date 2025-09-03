package com.techerAuth.teacher_auth_api.service;

import java.util.List;
import com.techerAuth.teacher_auth_api.DTO.UserRegistrationRequest;
import com.techerAuth.teacher_auth_api.entity.User;

public interface UserService {
    User registerUser(UserRegistrationRequest dto);
    User findUserByEmail(String email);
    List<User> getAllUsers();
    User getCurrentUser(String email);
}
