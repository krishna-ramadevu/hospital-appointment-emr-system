package com.hospital.emr.entity;

import com.hospital.emr.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Represents a hospital appointment between a Patient and a Doctor.
 * Includes token number, date, time, and current status.
 */
@Entity
@Table(name = "appointments")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Auto-generated daily token number per doctor
    private Integer tokenNumber;

    // Patient who booked the appointment
    @ManyToOne
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    // Doctor assigned to the appointment
    @ManyToOne
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    // Appointment date
    @Column(nullable = false)
    private LocalDate date;

    // Appointment time slot
    @Column(nullable = false)
    private LocalTime time;

    // Current status of the appointment
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AppointmentStatus status;

    // Reason provided by the patient for booking
    private String reason;

    // One-to-one relationship with the EMR medical record
    @OneToOne(mappedBy = "appointment", cascade = CascadeType.ALL)
    private MedicalRecord medicalRecord;
}
