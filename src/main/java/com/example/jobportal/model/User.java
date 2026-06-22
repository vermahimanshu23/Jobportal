package com.example.jobportal.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String password;

    private String role; // ADMIN, JOB_SEEKER, COMPANY
    private String fullName;

private String phone;

private String skills;

private String college;

private String degree;

private String linkedin;

private String github;

private String resume;

private String profilePic;

@Column(length = 1000)
private String about;
}