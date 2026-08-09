package com.hospital.hms.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.*;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class AiService {

    @Value("${ollama.api.url}")
    private String ollamaUrl;

    @Value("${ollama.model}")
    private String modelName;

    private final RestTemplate restTemplate = new RestTemplate();

    public String analyzeSymptoms(String symptoms) {
        try {
            String prompt = """
                You are a medical AI assistant for a hospital system. Based on the symptoms provided, 
                give a preliminary analysis. Always recommend consulting a doctor for definitive diagnosis.
                
                Symptoms: %s
                
                Provide your analysis in the following format:
                1. Possible Conditions (list 2-3 possibilities)
                2. Urgency Level (Low/Medium/High)
                3. Recommended Actions
                4. General Advice
                """.formatted(symptoms);

            return callOllama(prompt);
        } catch (Exception e) {
            log.error("Error calling Ollama: {}", e.getMessage());
            return "AI service unavailable. Please try again later.";
        }
    }

    public String getHealthAdvice(String symptoms, String additionalInfo) {
        try {
            String prompt = """
                As a hospital health advisor, suggest lifestyle changes and preventive measures 
                based on the following health profile:
                
                Current Symptoms: %s
                Additional Information: %s
                
                Provide:
                1. Dietary Recommendations
                2. Exercise Suggestions
                3. Lifestyle Modifications
                4. Warning Signs to Watch
                """.formatted(symptoms, additionalInfo != null ? additionalInfo : "None provided");

            return callOllama(prompt);
        } catch (Exception e) {
            return "AI service unavailable.";
        }
    }

    public String getDrugInteraction(String drug1, String drug2) {
        try {
            String prompt = """
                You are a pharmacy AI assistant. Analyze potential drug interactions between:
                Drug 1: %s
                Drug 2: %s
                
                Provide:
                1. Interaction Level (None/Low/Moderate/High/Severe)
                2. Description of interaction
                3. Recommendations
                """.formatted(drug1, drug2);

            return callOllama(prompt);
        } catch (Exception e) {
            return "AI service unavailable.";
        }
    }

    public String getPatientSummary(String patientHistory) {
        try {
            String prompt = """
                As a medical AI assistant, provide a summary of the patient's medical history:
                
                Patient History: %s
                
                Provide:
                1. Key Health Metrics
                2. Chronic Conditions
                3. Current Medications Summary
                4. Risk Factors
                5. Recommendations for care
                """.formatted(patientHistory);

            return callOllama(prompt);
        } catch (Exception e) {
            return "AI service unavailable.";
        }
    }

    private String callOllama(String prompt) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        
        Map<String, Object> body = new HashMap<>();
        body.put("model", modelName);
        body.put("prompt", prompt);
        body.put("stream", false);

        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        
        try {
            ResponseEntity<Map> response = restTemplate.exchange(
                ollamaUrl, HttpMethod.POST, entity, Map.class
            );

            if (response.getBody() != null && response.getBody().containsKey("response")) {
                return (String) response.getBody().get("response");
            }
        } catch (Exception e) {
            log.error("Ollama call failed: {}", e.getMessage());
        }
        
        return "No response from AI model. Please ensure Ollama is running.";
    }
}
