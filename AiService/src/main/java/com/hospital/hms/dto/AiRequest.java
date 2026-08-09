package com.hospital.hms.dto;

import lombok.Data;

@Data
public class AiRequest {
    private String symptoms;
    private String additionalInfo;
    private String drug1;
    private String drug2;
    private String patientHistory;
}
