package com.hospital.emr.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Represents an Electronic Medical Record (EMR) created by a doctor
 * after a completed appointment. Links patient, doctor, and appointment.
 */
@Entity
@Table(name = "medical_records")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MedicalRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Patient this medical record belongs to
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    // Doctor who created this medical record
    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    // The specific appointment this record is linked to
    @OneToOne
    @JoinColumn(name = "appointment_id", nullable = false, unique = true)
    private Appointment appointment;

    // Doctor's diagnosis notes
    @Column(length = 1000)
    private String diagnosis;

    // Prescribed medicines and instructions
    @Column(length = 1000)
    private String prescription;

    // Date the medical record was created
    private LocalDate date;
}
