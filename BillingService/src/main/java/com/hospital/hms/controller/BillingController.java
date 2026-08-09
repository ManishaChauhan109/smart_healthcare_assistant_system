package com.hospital.hms.controller;

import com.hospital.hms.dto.InvoiceRequest;
import com.hospital.hms.entity.Invoice;
import com.hospital.hms.service.BillingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/billing")
@RequiredArgsConstructor
public class BillingController {

    private final BillingService billingService;

    @PostMapping
    public ResponseEntity<Invoice> createInvoice(@RequestBody InvoiceRequest request) {
        return ResponseEntity.ok(billingService.createInvoice(request));
    }

    @GetMapping
    public ResponseEntity<List<Invoice>> getAllInvoices() {
        return ResponseEntity.ok(billingService.getAllInvoices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Invoice> getInvoiceById(@PathVariable String id) {
        return ResponseEntity.ok(billingService.getInvoiceById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Invoice>> getPatientInvoices(@PathVariable String patientId) {
        return ResponseEntity.ok(billingService.getPatientInvoices(patientId));
    }

    @PutMapping("/{id}/pay")
    public ResponseEntity<Invoice> markAsPaid(@PathVariable String id) {
        return ResponseEntity.ok(billingService.markAsPaid(id));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Invoice> cancelInvoice(@PathVariable String id) {
        return ResponseEntity.ok(billingService.cancelInvoice(id));
    }
}
 