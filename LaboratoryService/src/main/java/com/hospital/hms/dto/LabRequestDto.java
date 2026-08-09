package com.hospital.hms.dto;

import lombok.Data;

@Data
public class LabRequestDto {
    private String patientId;
    private String doctorId;
    private String testType;
    private String description;
    private String priority;
    private String result;
}
