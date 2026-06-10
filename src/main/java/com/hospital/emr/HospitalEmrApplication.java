package com.hospital.emr;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main entry point for the Hospital Appointment & EMR Management System.
 * Bootstraps the Spring Boot application context.
 */
@SpringBootApplication
public class HospitalEmrApplication {

    public static void main(String[] args) {
        SpringApplication.run(HospitalEmrApplication.class, args);
    }
}
