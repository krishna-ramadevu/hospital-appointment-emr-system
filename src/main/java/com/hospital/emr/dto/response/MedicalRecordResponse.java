package com.hospital.emr.dto.response;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

/**
 * Response DTO for returning EMR (Electronic Medical Record) details to the client.
 */
@Data
@Builder
public class MedicalRecordResponse {

    private Long id;
    private Long patientId;
    private String patientName;
    private Long doctorId;
    private String doctorName;
    private Long appointmentId;
    private String diagnosis;
    private String prescription;
    private LocalDate date;
}
