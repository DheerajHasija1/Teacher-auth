package com.techerAuth.teacher_auth_api.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.techerAuth.teacher_auth_api.entity.User;
import com.techerAuth.teacher_auth_api.service.UserService;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin(origins = "*")
public class TeacherController {

    @Autowired
    private UserService userService;

    // Admin can see all teachers
    @GetMapping("/all")
    public ResponseEntity<List<User>> getAllTeachers() {
        List<User> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    // Individual teacher can see own data
    @GetMapping("/me")
    public ResponseEntity<User> getMyData(Authentication authentication) {
        String email = authentication.getName();
        User user = userService.getCurrentUser(email);
        return ResponseEntity.ok(user);
    }
}
