package com.hospital.hms.service;

import com.hospital.hms.dto.LabRequestDto;
import com.hospital.hms.entity.LabRequest;
import com.hospital.hms.kafka.LabEventProducer;
import com.hospital.hms.repository.LabRequestRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LaboratoryService {

    private final LabRequestRepository labRequestRepository;
    private final LabEventProducer eventProducer;

    public LabRequest createLabRequest(LabRequestDto dto) {
        LabRequest request = LabRequest.builder()
                .patientId(dto.getPatientId())
                .doctorId(dto.getDoctorId())
                .testType(dto.getTestType())
                .description(dto.getDescription())
                .priority(dto.getPriority() != null ? dto.getPriority() : "NORMAL")
                .build();

        LabRequest saved = labRequestRepository.save(request);
        eventProducer.sendLabRequestCreated(saved.getId(), saved.getPatientId(), saved.getTestType());
        
        return saved;
    }

    public List<LabRequest> getAllLabRequests() {
        return labRequestRepository.findAll();
    }

    public LabRequest getLabRequestById(String id) {
        return labRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lab request not found"));
    }

    public List<LabRequest> getPendingRequests() {
        return labRequestRepository.findByStatus("PENDING");
    }

    public List<LabRequest> getPatientLabRequests(String patientId) {
        return labRequestRepository.findByPatientId(patientId);
    }

    public LabRequest assignToTechnician(String requestId, String technicianId) {
        LabRequest request = labRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Lab request not found"));
        
        request.setTechnicianId(technicianId);
        request.setStatus("IN_PROGRESS");
        
        return labRequestRepository.save(request);
    }

    public LabRequest completeLabRequest(String id, LabRequestDto dto) {
        LabRequest request = labRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lab request not found"));

        request.setResult(dto.getResult());
        request.setStatus("COMPLETED");
        request.setCompletedAt(LocalDateTime.now());

        LabRequest updated = labRequestRepository.save(request);
        eventProducer.sendLabResultReady(updated.getId(), updated.getPatientId(), updated.getTestType());
        
        return updated;
    }

    public LabRequest cancelLabRequest(String id) {
        LabRequest request = labRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Lab request not found"));
        
        request.setStatus("CANCELLED");
        return labRequestRepository.save(request);
    }
}

