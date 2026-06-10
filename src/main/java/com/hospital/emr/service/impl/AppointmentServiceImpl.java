package com.hospital.emr.service.impl;

import com.hospital.emr.dto.request.AppointmentRequest;
import com.hospital.emr.dto.response.AppointmentResponse;
import com.hospital.emr.entity.Appointment;
import com.hospital.emr.entity.Doctor;
import com.hospital.emr.entity.Patient;
import com.hospital.emr.enums.AppointmentStatus;
import com.hospital.emr.exception.ResourceNotFoundException;
import com.hospital.emr.repository.AppointmentRepository;
import com.hospital.emr.repository.DoctorRepository;
import com.hospital.emr.repository.PatientRepository;
import com.hospital.emr.service.AppointmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of AppointmentService.
 * Contains business logic for appointment creation including:
 * - Conflict validation (no two appointments at the same date/time per doctor)
 * - Automatic daily token number generation per doctor
 */
@Service
@RequiredArgsConstructor
public class AppointmentServiceImpl implements AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;

    /**
     * Books a new appointment with conflict check and token assignment.
     *
     * Business Rules:
     * 1. A doctor cannot have two appointments at the same date and time (conflict check).
     * 2. Token number = count of doctor's appointments that day + 1 (auto-increment per doctor per day).
     */
    @Override
    public AppointmentResponse createAppointment(AppointmentRequest request) {
        // Fetch patient and doctor
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + request.getPatientId()));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + request.getDoctorId()));

        // BUSINESS RULE 1: Appointment conflict validation
        boolean conflictExists = appointmentRepository.existsByDoctorAndDateAndTime(
                doctor, request.getDate(), request.getTime());
        if (conflictExists) {
            throw new IllegalArgumentException(
                    "Doctor already has an appointment on " + request.getDate() + " at " + request.getTime()
                            + ". Please choose a different time slot.");
        }

        // BUSINESS RULE 2: Generate daily token number (1-based count)
        long existingAppointmentsToday = appointmentRepository.countByDoctorAndDate(doctor, request.getDate());
        int tokenNumber = (int) (existingAppointmentsToday + 1);

        // Create and persist the appointment
        Appointment appointment = Appointment.builder()
                .patient(patient)
                .doctor(doctor)
                .date(request.getDate())
                .time(request.getTime())
                .status(AppointmentStatus.SCHEDULED)
                .reason(request.getReason())
                .tokenNumber(tokenNumber)
                .build();

        appointmentRepository.save(appointment);
        return mapToResponse(appointment);
    }

    /**
     * Returns a single appointment by ID.
     */
    @Override
    public AppointmentResponse getAppointmentById(Long id) {
        Appointment appointment = findAppointmentById(id);
        return mapToResponse(appointment);
    }

    /**
     * Returns all appointments for a specific patient.
     */
    @Override
    public List<AppointmentResponse> getAppointmentsByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));
        return appointmentRepository.findByPatient(patient)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns all appointments for a specific doctor.
     */
    @Override
    public List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId) {
        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + doctorId));
        return appointmentRepository.findByDoctor(doctor)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Updates the status of an appointment (e.g., SCHEDULED → COMPLETED or CANCELLED).
     */
    @Override
    public AppointmentResponse updateAppointmentStatus(Long id, AppointmentStatus status) {
        Appointment appointment = findAppointmentById(id);
        appointment.setStatus(status);
        appointmentRepository.save(appointment);
        return mapToResponse(appointment);
    }

    /**
     * Deletes an appointment by ID.
     */
    @Override
    public void deleteAppointment(Long id) {
        Appointment appointment = findAppointmentById(id);
        appointmentRepository.delete(appointment);
    }

    // Helper: fetches an appointment or throws 404
    private Appointment findAppointmentById(Long id) {
        return appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + id));
    }

    // Helper: maps Appointment entity to AppointmentResponse DTO
    private AppointmentResponse mapToResponse(Appointment appointment) {
        return AppointmentResponse.builder()
                .id(appointment.getId())
                .tokenNumber(appointment.getTokenNumber())
                .patientId(appointment.getPatient().getId())
                .patientName(appointment.getPatient().getUser().getFullName())
                .doctorId(appointment.getDoctor().getId())
                .doctorName(appointment.getDoctor().getUser().getFullName())
                .date(appointment.getDate())
                .time(appointment.getTime())
                .status(appointment.getStatus())
                .reason(appointment.getReason())
                .build();
    }
}
