package com.hospital.hms.controller;

import com.hospital.hms.dto.AiRequest;
import com.hospital.hms.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/analyze")
    public ResponseEntity<Map<String, String>> analyzeSymptoms(@RequestBody AiRequest request) {
        String response = aiService.analyzeSymptoms(request.getSymptoms());
        return ResponseEntity.ok(Map.of("response", response));
    }

    @PostMapping("/health-advisor")
    public ResponseEntity<Map<String, String>> getHealthAdvice(@RequestBody AiRequest request) {
        String response = aiService.getHealthAdvice(request.getSymptoms(), request.getAdditionalInfo());
        return ResponseEntity.ok(Map.of("response", response));
    }

    @PostMapping("/drug-interaction")
    public ResponseEntity<Map<String, String>> getDrugInteraction(@RequestBody AiRequest request) {
        String response = aiService.getDrugInteraction(request.getDrug1(), request.getDrug2());
        return ResponseEntity.ok(Map.of("response", response));
    }

    @PostMapping("/patient-summary")
    public ResponseEntity<Map<String, String>> getPatientSummary(@RequestBody AiRequest request) {
        String response = aiService.getPatientSummary(request.getPatientHistory());
        return ResponseEntity.ok(Map.of("response", response));
    }
}
