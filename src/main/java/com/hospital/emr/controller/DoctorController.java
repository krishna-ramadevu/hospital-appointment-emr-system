package com.hospital.emr.controller;

import com.hospital.emr.dto.request.DoctorRequest;
import com.hospital.emr.dto.response.DoctorResponse;
import com.hospital.emr.enums.Specialization;
import com.hospital.emr.service.DoctorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller for doctor profile management.
 * Secured with role-based access control (RBAC).
 */
@RestController
@RequestMapping("/doctors")
@RequiredArgsConstructor
public class DoctorController {

    private final DoctorService doctorService;

    /**
     * GET /doctors
     * Returns all doctors. Accessible by all authenticated users.
     */
    @GetMapping
    public ResponseEntity<List<DoctorResponse>> getAllDoctors() {
        return ResponseEntity.ok(doctorService.getAllDoctors());
    }

    /**
     * GET /doctors/{id}
     * Returns a doctor by ID. Accessible by all authenticated users.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DoctorResponse> getDoctorById(@PathVariable Long id) {
        return ResponseEntity.ok(doctorService.getDoctorById(id));
    }

    /**
     * GET /doctors/specialization/{specialization}
     * Returns doctors filtered by specialization. Accessible by all authenticated users.
     */
    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<DoctorResponse>> getDoctorsBySpecialization(
            @PathVariable Specialization specialization) {
        return ResponseEntity.ok(doctorService.getDoctorsBySpecialization(specialization));
    }

    /**
     * PUT /doctors/{id}
     * Updates a doctor's profile details. Admin and Doctor roles only.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN') or hasRole('DOCTOR')")
    public ResponseEntity<DoctorResponse> updateDoctor(
            @PathVariable Long id,
            @Valid @RequestBody DoctorRequest request) {
        return ResponseEntity.ok(doctorService.updateDoctor(id, request));
    }
}
