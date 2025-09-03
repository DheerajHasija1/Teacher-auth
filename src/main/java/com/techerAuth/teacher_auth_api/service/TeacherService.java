package com.techerAuth.teacher_auth_api.service;

import java.util.List;
import java.util.Optional;

import com.techerAuth.teacher_auth_api.entity.Teacher;

public interface TeacherService {

    List<Teacher> getAllTeachers();

    Optional<Teacher> getTeacherById(Long id);

    Optional<Teacher> getTeacherByUserId(Long userId);
}

