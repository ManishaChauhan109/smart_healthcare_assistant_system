package com.hospital.hms.service;

import com.hospital.hms.dto.PrescriptionRequest;
import com.hospital.hms.entity.Prescription;
import com.hospital.hms.repository.PrescriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PharmacyService {

    private final PrescriptionRepository prescriptionRepository;

    public Prescription createPrescription(PrescriptionRequest request) {
        Prescription prescription = Prescription.builder()
                .patientId(request.getPatientId())
                .doctorId(request.getDoctorId())
                .medicines(request.getMedicines())
                .dosage(request.getDosage())
                .instructions(request.getInstructions())
                .build();

        if (request.getValidityDays() != null) {
            prescription.setExpiresAt(LocalDateTime.now().plusDays(request.getValidityDays()));
        }

        return prescriptionRepository.save(prescription);
    }

    public List<Prescription> getAllPrescriptions() {
        return prescriptionRepository.findAll();
    }

    public Prescription getPrescriptionById(String id) {
        return prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
    }

    public List<Prescription> getPatientPrescriptions(String patientId) {
        return prescriptionRepository.findByPatientId(patientId);
    }

    public List<Prescription> getDoctorPrescriptions(String doctorId) {
        return prescriptionRepository.findByDoctorId(doctorId);
    }

    public Prescription fulfillPrescription(String id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        
        if (!"ACTIVE".equals(prescription.getStatus())) {
            throw new RuntimeException("Prescription is not active");
        }
        
        prescription.setStatus("FULFILLED");
        return prescriptionRepository.save(prescription);
    }

    public Prescription cancelPrescription(String id) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        
        prescription.setStatus("CANCELLED");
        return prescriptionRepository.save(prescription);
    }

    public Prescription renewPrescription(String id, Integer validityDays) {
        Prescription prescription = prescriptionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prescription not found"));
        
        prescription.setStatus("ACTIVE");
        prescription.setExpiresAt(LocalDateTime.now().plusDays(validityDays != null ? validityDays : 30));
        
        return prescriptionRepository.save(prescription);
    }
}
