package com.hospital.emr.entity;

import com.hospital.emr.enums.Role;
import jakarta.persistence.*;
import lombok.*;

/**
 * Represents a system user. Serves as the base authentication entity
 * for Patients, Doctors, and Admins.
 */
@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Full name of the user
    @Column(nullable = false)
    private String fullName;

    // Unique email used for login
    @Column(nullable = false, unique = true)
    private String email;

    // BCrypt-encoded password
    @Column(nullable = false)
    private String password;

    // Role assigned to this user (PATIENT, DOCTOR, ADMIN)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // Contact phone number
    private String phoneNumber;
}
