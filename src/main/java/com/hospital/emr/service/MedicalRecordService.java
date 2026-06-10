package com.hospital.emr.service;

import com.hospital.emr.dto.request.MedicalRecordRequest;
import com.hospital.emr.dto.response.MedicalRecordResponse;

import java.util.List;

/**
 * Service interface for Electronic Medical Record (EMR) management.
 */
public interface MedicalRecordService {

    MedicalRecordResponse createMedicalRecord(MedicalRecordRequest request);

    MedicalRecordResponse getMedicalRecordById(Long id);

    List<MedicalRecordResponse> getMedicalRecordsByPatient(Long patientId);
}
