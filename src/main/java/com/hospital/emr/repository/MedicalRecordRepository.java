package com.hospital.emr.repository;

import com.hospital.emr.entity.MedicalRecord;
import com.hospital.emr.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for MedicalRecord entity.
 * Provides CRUD and patient-based record lookups.
 */
@Repository
public interface MedicalRecordRepository extends JpaRepository<MedicalRecord, Long> {

    // Find all medical records for a specific patient
    List<MedicalRecord> findByPatient(Patient patient);
}
