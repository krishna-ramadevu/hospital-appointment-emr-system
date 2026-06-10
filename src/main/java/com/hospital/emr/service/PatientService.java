package com.hospital.emr.service;

import com.hospital.emr.dto.request.PatientRequest;
import com.hospital.emr.dto.response.PatientResponse;

import java.util.List;

/**
 * Service interface for patient profile management.
 */
public interface PatientService {

    PatientResponse getPatientById(Long id);

    PatientResponse updatePatient(Long id, PatientRequest request);

    List<PatientResponse> getAllPatients();
}
