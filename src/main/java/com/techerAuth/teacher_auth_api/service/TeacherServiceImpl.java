package com.techerAuth.teacher_auth_api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.techerAuth.teacher_auth_api.entity.Teacher;
import com.techerAuth.teacher_auth_api.repository.TeacherRepository;

@Service
public class TeacherServiceImpl implements TeacherService {

    @Autowired
    private TeacherRepository teacherRepository;

    @Override
    public List<Teacher> getAllTeachers() {
        return teacherRepository.findAll();
    }

    @Override
    public Optional<Teacher> getTeacherById(Long id) {
        return teacherRepository.findById(id);
    }

    @Override
    public Optional<Teacher> getTeacherByUserId(Long userId) {
        // Assuming TeacherRepository has this method defined
        return teacherRepository.findByUserId(userId);
    }
}
