package com.hospital.hms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.hms.dto.PrescriptionRequest;
import com.hospital.hms.entity.Prescription;
import com.hospital.hms.service.PharmacyService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/pharmacy")
@RequiredArgsConstructor
public class PharmacyController {

    @Autowired
    private final PharmacyService pharmacyService;


    @PostMapping
    public ResponseEntity<Prescription> createPrescription(@RequestBody PrescriptionRequest request) {
        return ResponseEntity.ok(pharmacyService.createPrescription(request));
    }

    @GetMapping
    public ResponseEntity<List<Prescription>> getAllPrescriptions() {
        return ResponseEntity.ok(pharmacyService.getAllPrescriptions());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Prescription> getPrescriptionById(@PathVariable String id) {
        return ResponseEntity.ok(pharmacyService.getPrescriptionById(id));
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<Prescription>> getPatientPrescriptions(@PathVariable String patientId) {
        return ResponseEntity.ok(pharmacyService.getPatientPrescriptions(patientId));
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<List<Prescription>> getDoctorPrescriptions(@PathVariable String doctorId) {
        return ResponseEntity.ok(pharmacyService.getDoctorPrescriptions(doctorId));
    }

    @PutMapping("/{id}/fulfill")
    public ResponseEntity<Prescription> fulfillPrescription(@PathVariable String id) {
        return ResponseEntity.ok(pharmacyService.fulfillPrescription(id));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Prescription> cancelPrescription(@PathVariable String id) {
        return ResponseEntity.ok(pharmacyService.cancelPrescription(id));
    }

    @PutMapping("/{id}/renew")
    public ResponseEntity<Prescription> renewPrescription(@PathVariable String id, 
            @RequestParam(required = false, defaultValue = "30") Integer validityDays) {
        return ResponseEntity.ok(pharmacyService.renewPrescription(id, validityDays));
    }
}
