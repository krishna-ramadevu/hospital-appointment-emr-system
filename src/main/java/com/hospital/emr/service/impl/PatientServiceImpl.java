package com.hospital.emr.service.impl;

import com.hospital.emr.dto.request.PatientRequest;
import com.hospital.emr.dto.response.PatientResponse;
import com.hospital.emr.entity.Patient;
import com.hospital.emr.exception.ResourceNotFoundException;
import com.hospital.emr.repository.PatientRepository;
import com.hospital.emr.service.PatientService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of PatientService.
 * Handles retrieval and update of patient profiles.
 */
@Service
@RequiredArgsConstructor
public class PatientServiceImpl implements PatientService {

    private final PatientRepository patientRepository;

    /**
     * Returns a single patient by ID.
     */
    @Override
    public PatientResponse getPatientById(Long id) {
        Patient patient = findPatientById(id);
        return mapToResponse(patient);
    }

    /**
     * Updates the address and date of birth of an existing patient.
     */
    @Override
    public PatientResponse updatePatient(Long id, PatientRequest request) {
        Patient patient = findPatientById(id);
        patient.setDateOfBirth(request.getDateOfBirth());
        patient.setAddress(request.getAddress());
        patientRepository.save(patient);
        return mapToResponse(patient);
    }

    /**
     * Returns a list of all registered patients.
     */
    @Override
    public List<PatientResponse> getAllPatients() {
        return patientRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Helper: fetches a patient or throws 404
    private Patient findPatientById(Long id) {
        return patientRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Patient not found with ID: " + id));
    }

    // Helper: maps Patient entity to PatientResponse DTO
    private PatientResponse mapToResponse(Patient patient) {
        return PatientResponse.builder()
                .id(patient.getId())
                .userId(patient.getUser().getId())
                .fullName(patient.getUser().getFullName())
                .email(patient.getUser().getEmail())
                .phoneNumber(patient.getUser().getPhoneNumber())
                .dateOfBirth(patient.getDateOfBirth())
                .address(patient.getAddress())
                .build();
    }
}
