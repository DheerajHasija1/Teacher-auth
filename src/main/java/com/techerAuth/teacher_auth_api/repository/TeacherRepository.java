package com.techerAuth.teacher_auth_api.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.techerAuth.teacher_auth_api.entity.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
    Optional<Teacher> findByUserId(Long userId);
}
