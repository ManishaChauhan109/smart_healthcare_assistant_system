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
public class InvoiceEventProducer {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public void sendInvoiceCreated(String invoiceId, String patientId, Double amount) {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "INVOICE_CREATED");
        event.put("invoiceId", invoiceId);
        event.put("patientId", patientId);
        event.put("amount", amount);
        event.put("timestamp", System.currentTimeMillis());

        kafkaTemplate.send("billing-events", invoiceId, event.toString());
        log.info("Invoice created event sent: {}", invoiceId);
    }

    public void sendInvoicePaid(String invoiceId, String patientId) {
        Map<String, Object> event = new HashMap<>();
        event.put("type", "INVOICE_PAID");
        event.put("invoiceId", invoiceId);
        event.put("patientId", patientId);
        event.put("timestamp", System.currentTimeMillis());

        kafkaTemplate.send("billing-events", invoiceId, event.toString());
        log.info("Invoice paid event sent: {}", invoiceId);
    }
}
