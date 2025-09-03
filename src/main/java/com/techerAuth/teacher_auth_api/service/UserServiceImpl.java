package com.techerAuth.teacher_auth_api.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.techerAuth.teacher_auth_api.DTO.UserRegistrationRequest;
import com.techerAuth.teacher_auth_api.entity.Teacher;
import com.techerAuth.teacher_auth_api.entity.User;
import com.techerAuth.teacher_auth_api.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    @Override
    public User registerUser(UserRegistrationRequest dto) {
        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setEmail(dto.getEmail());
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        Teacher teacher = new Teacher();
        teacher.setUser(user);
        teacher.setUniversityName(dto.getUniversityName());
        teacher.setGender(dto.getGender());
        teacher.setYearJoined(dto.getYearJoined());

        user.setTeacher(teacher);

        return userRepository.save(user);
    }

    @Override
    public User findUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User getCurrentUser(String email) {
        return findUserByEmail(email);
    }
}
