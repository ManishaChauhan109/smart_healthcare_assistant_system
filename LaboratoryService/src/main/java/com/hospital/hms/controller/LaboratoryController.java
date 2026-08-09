package com.hospital.hms.controller;

import com.hospital.hms.dto.LabRequestDto;
import com.hospital.hms.entity.LabRequest;
import com.hospital.hms.service.LaboratoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/lab")
@RequiredArgsConstructor
public class LaboratoryController {

    private final LaboratoryService laboratoryService;

    @PostMapping
    public ResponseEntity<LabRequest> createLabRequest(@RequestBody LabRequestDto dto) {
        return ResponseEntity.ok(laboratoryService.createLabRequest(dto));
    }

    @GetMapping
    public ResponseEntity<List<LabRequest>> getAllLabRequests() {
        return ResponseEntity.ok(laboratoryService.getAllLabRequests());
    }

    @GetMapping("/{id}")
    public ResponseEntity<LabRequest> getLabRequestById(@PathVariable String id) {
        return ResponseEntity.ok(laboratoryService.getLabRequestById(id));
    }

    @GetMapping("/pending")
    public ResponseEntity<List<LabRequest>> getPendingRequests() {
        return ResponseEntity.ok(laboratoryService.getPendingRequests());
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<LabRequest>> getPatientLabRequests(@PathVariable String patientId) {
        return ResponseEntity.ok(laboratoryService.getPatientLabRequests(patientId));
    }

    @PutMapping("/{id}/assign")
    public ResponseEntity<LabRequest> assignToTechnician(@PathVariable String id, 
            @RequestParam String technicianId) {
        return ResponseEntity.ok(laboratoryService.assignToTechnician(id, technicianId));
    }

    @PutMapping("/{id}/complete")
    public ResponseEntity<LabRequest> completeLabRequest(@PathVariable String id, 
            @RequestBody LabRequestDto dto) {
        return ResponseEntity.ok(laboratoryService.completeLabRequest(id, dto));
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<LabRequest> cancelLabRequest(@PathVariable String id) {
        return ResponseEntity.ok(laboratoryService.cancelLabRequest(id));
    }
}
