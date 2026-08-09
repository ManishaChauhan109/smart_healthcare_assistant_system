package com.hospital.hms.dto;

import lombok.Data;

@Data
public class PrescriptionResponse {
    private String id;
    private String patientId;
    private String doctorId;
    private String medicines;
    private String dosage;
    private String instructions;
    private String status;
    private String createdAt;
    private String expiresAt;
}
