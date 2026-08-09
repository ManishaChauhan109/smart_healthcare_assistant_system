package com.hospital.hms.dto;

import lombok.Data;

@Data
public class PrescriptionRequest {
    private String patientId;
    private String doctorId;
    private String medicines;
    private String dosage;
    private String instructions;
    private Integer validityDays;
}
