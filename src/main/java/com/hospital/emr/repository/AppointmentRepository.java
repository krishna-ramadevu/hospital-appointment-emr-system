package com.hospital.emr.repository;

import com.hospital.emr.entity.Appointment;
import com.hospital.emr.entity.Doctor;
import com.hospital.emr.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * JPA Repository for Appointment entity.
 * Supports conflict detection and doctor-wise daily token generation.
 */
@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Fetch all appointments for a specific patient
    List<Appointment> findByPatient(Patient patient);

    // Fetch all appointments for a specific doctor
    List<Appointment> findByDoctor(Doctor doctor);

    // Check if a doctor already has an appointment at the given date and time
    // Used for appointment conflict validation
    boolean existsByDoctorAndDateAndTime(Doctor doctor, LocalDate date, LocalTime time);

    // Count appointments for a doctor on a specific date (used for token generation)
    @Query("SELECT COUNT(a) FROM Appointment a WHERE a.doctor = :doctor AND a.date = :date")
    long countByDoctorAndDate(@Param("doctor") Doctor doctor, @Param("date") LocalDate date);
}
