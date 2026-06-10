package com.hospital.emr.dto.response;

import com.hospital.emr.enums.AppointmentStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

/**
 * Response DTO for returning appointment details to the client.
 */
@Data
@Builder
public class AppointmentResponse {

    private Long id;
    private Integer tokenNumber;
    private Long patientId;
    private String patientName;
    private Long doctorId;
    private String doctorName;
    private LocalDate date;
    private LocalTime time;
    private AppointmentStatus status;
    private String reason;
}
