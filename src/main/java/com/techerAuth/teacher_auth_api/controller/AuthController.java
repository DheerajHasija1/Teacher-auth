package com.techerAuth.teacher_auth_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.techerAuth.teacher_auth_api.response.*;
import com.techerAuth.teacher_auth_api.DTO.LoginRequest;
import com.techerAuth.teacher_auth_api.DTO.UserRegistrationRequest;
import com.techerAuth.teacher_auth_api.config.JwtProvider;
import com.techerAuth.teacher_auth_api.entity.User;
import com.techerAuth.teacher_auth_api.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtProvider jwtProvider;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationRequest request) {
        try {
            User user = userService.registerUser(request);
            return ResponseEntity.ok("Teacher registered successfully with ID: " + user.getId());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequest request) {
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

            String jwt = jwtProvider.generateToken(authentication);
            User user = userService.findUserByEmail(request.getEmail());

            return ResponseEntity.ok(new JwtResponse(jwt, user.getId(), user.getEmail(), user.getFirstName() +
                    " " + user.getLastName(), user.getRole().name()));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Invalid credentials");
        }
    }
}
