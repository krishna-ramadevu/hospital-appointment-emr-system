package com.hospital.emr.service.impl;

import com.hospital.emr.dto.request.DoctorRequest;
import com.hospital.emr.dto.response.DoctorResponse;
import com.hospital.emr.entity.Doctor;
import com.hospital.emr.enums.Specialization;
import com.hospital.emr.exception.ResourceNotFoundException;
import com.hospital.emr.repository.DoctorRepository;
import com.hospital.emr.service.DoctorService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Implementation of DoctorService.
 * Handles listing, retrieval, filtering by specialization, and updating doctor profiles.
 */
@Service
@RequiredArgsConstructor
public class DoctorServiceImpl implements DoctorService {

    private final DoctorRepository doctorRepository;

    /**
     * Returns a list of all registered doctors.
     */
    @Override
    public List<DoctorResponse> getAllDoctors() {
        return doctorRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Returns a single doctor by ID.
     */
    @Override
    public DoctorResponse getDoctorById(Long id) {
        Doctor doctor = findDoctorById(id);
        return mapToResponse(doctor);
    }

    /**
     * Returns all doctors with the given specialization.
     */
    @Override
    public List<DoctorResponse> getDoctorsBySpecialization(Specialization specialization) {
        return doctorRepository.findBySpecialization(specialization)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    /**
     * Updates the professional details (specialization, experience, fee) of a doctor.
     */
    @Override
    public DoctorResponse updateDoctor(Long id, DoctorRequest request) {
        Doctor doctor = findDoctorById(id);
        doctor.setSpecialization(request.getSpecialization());
        doctor.setExperience(request.getExperience());
        doctor.setConsultationFee(request.getConsultationFee());
        doctorRepository.save(doctor);
        return mapToResponse(doctor);
    }

    // Helper: fetches a doctor or throws 404
    private Doctor findDoctorById(Long id) {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Doctor not found with ID: " + id));
    }

    // Helper: maps Doctor entity to DoctorResponse DTO
    private DoctorResponse mapToResponse(Doctor doctor) {
        return DoctorResponse.builder()
                .id(doctor.getId())
                .userId(doctor.getUser().getId())
                .fullName(doctor.getUser().getFullName())
                .email(doctor.getUser().getEmail())
                .phoneNumber(doctor.getUser().getPhoneNumber())
                .specialization(doctor.getSpecialization())
                .experience(doctor.getExperience())
                .consultationFee(doctor.getConsultationFee())
                .build();
    }
}
