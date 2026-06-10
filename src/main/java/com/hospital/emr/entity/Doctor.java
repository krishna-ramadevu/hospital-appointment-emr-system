package com.hospital.emr.entity;

import com.hospital.emr.enums.Specialization;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

/**
 * Represents a doctor profile linked to a User account.
 * Contains professional details like specialization and fees.
 */
@Entity
@Table(name = "doctors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Doctor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // One-to-one relationship with the User entity
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    // Medical specialization of the doctor
    @Enumerated(EnumType.STRING)
    private Specialization specialization;

    // Years of professional experience
    private Integer experience;

    // Consultation fee charged per visit
    private Double consultationFee;

    // Appointments assigned to this doctor
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments;
}
