package com.diuhealthcarecure.backend.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "doctors")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id")
    private Long userId;

    @Column(name = "full_name")
    private String fullName;

    @Column
    private String gender;

    @Column
    private String phone;

    @Column
    private String specialty;

    @Column
    private Double fee;

    @Column(name = "profile_image")
    private String profileImage;

    @Column
    private String credentials;

    @Column
    private String email;
}
