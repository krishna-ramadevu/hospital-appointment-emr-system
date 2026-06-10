package com.hospital.emr.dto.response;

import com.hospital.emr.enums.Specialization;
import lombok.Builder;
import lombok.Data;

/**
 * Response DTO for returning doctor profile data to the client.
 */
@Data
@Builder
public class DoctorResponse {

    private Long id;
    private Long userId;
    private String fullName;
    private String email;
    private String phoneNumber;
    private Specialization specialization;
    private Integer experience;
    private Double consultationFee;
}
