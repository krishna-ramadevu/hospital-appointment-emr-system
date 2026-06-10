package com.hospital.emr.repository;

import com.hospital.emr.entity.Doctor;
import com.hospital.emr.entity.User;
import com.hospital.emr.enums.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * JPA Repository for Doctor entity.
 * Provides CRUD operations and specialization-based lookups.
 */
@Repository
public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    // Find all doctors with a specific specialization
    List<Doctor> findBySpecialization(Specialization specialization);

    // Find a doctor by their linked User entity
    Optional<Doctor> findByUser(User user);

    // Check if a user already has a doctor profile
    boolean existsByUser(User user);
}
