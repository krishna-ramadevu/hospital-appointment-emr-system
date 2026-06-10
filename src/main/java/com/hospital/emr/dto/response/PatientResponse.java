package com.hospital.emr.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

/**
 * Response DTO for returning patient profile data to the client.
 */
@Data
@Builder
public class PatientResponse {

    private Long id;
    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private LocalDate dateOfBirth;
    private String address;
}
