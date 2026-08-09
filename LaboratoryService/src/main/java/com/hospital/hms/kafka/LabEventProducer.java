package com.hospital.hms.kafka;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class LabEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendLabRequestCreated(String requestId, String patientId, String testType) {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "LAB_REQUEST_CREATED");
        event.put("requestId", requestId);
        event.put("patientId", patientId);
        event.put("testType", testType);
        event.put("timestamp", System.currentTimeMillis());

        kafkaTemplate.send("lab-events", requestId, event.toString());
        log.info("Lab request created event sent: {}", requestId);
    }

    public void sendLabResultReady(String requestId, String patientId, String testType) {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "LAB_RESULT_READY");
        event.put("requestId", requestId);
        event.put("patientId", patientId);
        event.put("testType", testType);
        event.put("timestamp", System.currentTimeMillis());

        kafkaTemplate.send("lab-events", requestId, event.toString());
        log.info("Lab result ready event sent: {}", requestId);
    }
}
