package com.hospital.emr.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Generic API response wrapper used for success/failure messages.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {

    // Whether the operation was successful
    private boolean success;

    // Human-readable message describing the result
    private String message;
}
