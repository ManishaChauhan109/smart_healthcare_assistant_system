package com.hospital.hms.dto;

import lombok.Data;

@Data
public class InvoiceRequest {
    private String patientId;
    private Double amount;
    private String description;
    private String paymentMethod;
}
