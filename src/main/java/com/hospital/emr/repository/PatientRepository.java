package com.hospital.emr.repository;

import com.hospital.emr.entity.Patient;
import com.hospital.emr.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * JPA Repository for Patient entity.
 * Provides CRUD operations and user-based lookups.
 */
@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

    // Find a patient by their linked User entity
    Optional<Patient> findByUser(User user);

    // Check if a user already has a patient profile
    boolean existsByUser(User user);
}
