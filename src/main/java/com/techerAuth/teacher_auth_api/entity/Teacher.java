package com.techerAuth.teacher_auth_api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "teachers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JsonIgnore 
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "university_name", nullable = false)
    private String universityName;

    @Column(nullable = false)
    private String gender;

    @Column(name = "year_joined", nullable = false)
    private Integer yearJoined;
}
