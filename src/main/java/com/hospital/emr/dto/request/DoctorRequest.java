package com.hospital.emr.dto.request;

import com.hospital.emr.enums.Specialization;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * Request DTO for creating or updating a doctor profile.
 */
@Data
public class DoctorRequest {

    @NotNull(message = "Specialization is required")
    private Specialization specialization;

    @NotNull(message = "Experience is required")
    private Integer experience;

    @NotNull(message = "Consultation fee is required")
    private Double consultationFee;
}
