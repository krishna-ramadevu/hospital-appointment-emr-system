package com.hospital.emr.service.impl;

import com.hospital.emr.dto.request.MedicalRecordRequest;
import com.hospital.emr.dto.response.MedicalRecordResponse;
import com.hospital.emr.entity.Appointment;
import com.hospital.emr.entity.Doctor;
import com.hospital.emr.entity.MedicalRecord;
import com.hospital.emr.entity.Patient;
import com.hospital.emr.exception.ResourceNotFoundException;
import com.hospital.emr.repository.AppointmentRepository;
import com.hospital.emr.repository.DoctorRepository;
import com.hospital.emr.repository.MedicalRecordRepository;
import com.hospital.emr.repository.PatientRepository;
import com.hospital.emr.service.MedicalRecordService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of MedicalRecordService.
 * Handles creation and retrieval of Electronic Medical Records (EMR).
 */
@Service
@RequiredArgsConstructor
public class MedicalRecordServiceImpl implements MedicalRecordService {

    private final MedicalRecordRepository medicalRecordRepository;
    private final PatientRepository patientRepository;
    private final DoctorRepository doctorRepository;
    private final AppointmentRepository appointmentRepository;

    /**
     * Creates a new EMR record linked to a patient, doctor, and appointment.
     * Automatically sets the date to today.
     */
    @Override
    public MedicalRecordResponse createMedicalRecord(MedicalRecordRequest request) {
        Patient patient = patientRepository.findById(request.getPatientId())
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + request.getPatientId()));

        Doctor doctor = doctorRepository.findById(request.getDoctorId())
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + request.getDoctorId()));

        Appointment appointment = appointmentRepository.findById(request.getAppointmentId())
                .orElseThrow(() -> new ResourceNotFoundException("Appointment not found with ID: " + request.getAppointmentId()));

        MedicalRecord record = MedicalRecord.builder()
                .patient(patient)
                .doctor(doctor)
                .appointment(appointment)
                .diagnosis(request.getDiagnosis())
                .prescription(request.getPrescription())
                .date(LocalDate.now())
                .build();

        medicalRecordRepository.save(record);
        return mapToResponse(record);
    }

    /**
     * Returns a single medical record by ID.
     */
    @Override
    public MedicalRecordResponse getMedicalRecordById(Long id) {
        MedicalRecord record = medicalRecordRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Medical record not found with ID: " + id));
        return mapToResponse(record);
    }

    /**
     * Returns all medical records for a specific patient.
     */
    @Override
    public List<MedicalRecordResponse> getMedicalRecordsByPatient(Long patientId) {
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + patientId));
        return medicalRecordRepository.findByPatient(patient)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Helper: maps MedicalRecord entity to MedicalRecordResponse DTO
    private MedicalRecordResponse mapToResponse(MedicalRecord record) {
        return MedicalRecordResponse.builder()
                .id(record.getId())
                .patientId(record.getPatient().getId())
                .patientName(record.getPatient().getUser().getFullName())
                .doctorId(record.getDoctor().getId())
                .doctorName(record.getDoctor().getUser().getFullName())
                .appointmentId(record.getAppointment().getId())
                .diagnosis(record.getDiagnosis())
                .prescription(record.getPrescription())
                .date(record.getDate())
                .build();
    }
}
