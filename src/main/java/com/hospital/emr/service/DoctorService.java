package com.hospital.emr.service;

import com.hospital.emr.dto.request.DoctorRequest;
import com.hospital.emr.dto.response.DoctorResponse;
import com.hospital.emr.enums.Specialization;

import java.util.List;

/**
 * Service interface for doctor profile management.
 */
public interface DoctorService {

    List<DoctorResponse> getAllDoctors();

    DoctorResponse getDoctorById(Long id);

    List<DoctorResponse> getDoctorsBySpecialization(Specialization specialization);

    DoctorResponse updateDoctor(Long id, DoctorRequest request);
}
