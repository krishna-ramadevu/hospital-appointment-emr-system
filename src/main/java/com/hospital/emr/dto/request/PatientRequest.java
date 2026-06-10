package com.hospital.emr.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

/**
 * Request DTO for creating or updating a patient profile.
 */
@Data
public class PatientRequest {

    // Date of birth of the patient
    private LocalDate dateOfBirth;

    @NotBlank(message = "Address is required")
    private String address;
}
