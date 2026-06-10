package com.hospital.emr.service;

import com.hospital.emr.dto.request.AppointmentRequest;
import com.hospital.emr.dto.response.AppointmentResponse;
import com.hospital.emr.enums.AppointmentStatus;

import java.util.List;

/**
 * Service interface for appointment booking and management.
 */
public interface AppointmentService {

    AppointmentResponse createAppointment(AppointmentRequest request);

    AppointmentResponse getAppointmentById(Long id);

    List<AppointmentResponse> getAppointmentsByPatient(Long patientId);

    List<AppointmentResponse> getAppointmentsByDoctor(Long doctorId);

    AppointmentResponse updateAppointmentStatus(Long id, AppointmentStatus status);

    void deleteAppointment(Long id);
}
