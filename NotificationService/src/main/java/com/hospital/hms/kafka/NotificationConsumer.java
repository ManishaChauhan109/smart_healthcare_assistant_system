package com.hospital.hms.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.hms.entity.Notification;
import com.hospital.hms.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationConsumer {

    private final SimpMessagingTemplate messagingTemplate;
    private final NotificationRepository notificationRepository;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = {"billing-events"}, groupId = "hms-notification-group")
    public void consumeBillingEvents(String message) {
        log.info("Consumed billing event: {}", message);
        try {
            Map<String, Object> event = objectMapper.readValue(message, HashMap.class);
            
            Notification notification = Notification.builder()
                    .userId((String) event.get("patientId"))
                    .title("Billing Update")
                    .message(getBillingMessage(event))
                    .type("BILLING")
                    .build();
            
            notificationRepository.save(notification);
            messagingTemplate.convertAndSend("/queue/" + notification.getUserId(), notification);
            messagingTemplate.convertAndSend("/topic/notifications", notification);
        } catch (Exception e) {
            log.error("Error processing billing event: {}", e.getMessage());
        }
    }

    @KafkaListener(topics = {"lab-events"}, groupId = "hms-notification-group")
    public void consumeLabEvents(String message) {
        log.info("Consumed lab event: {}", message);
        try {
            Map<String, Object> event = objectMapper.readValue(message, HashMap.class);
            
            Notification notification = Notification.builder()
                    .userId((String) event.get("patientId"))
                    .title("Lab Results Update")
                    .message(getLabMessage(event))
                    .type("LAB")
                    .build();
            
            notificationRepository.save(notification);
            messagingTemplate.convertAndSend("/queue/" + notification.getUserId(), notification);
            messagingTemplate.convertAndSend("/topic/notifications", notification);
        } catch (Exception e) {
            log.error("Error processing lab event: {}", e.getMessage());
        }
    }

    private String getBillingMessage(Map<String, Object> event) {
        String type = (String) event.get("type");
        if ("INVOICE_CREATED".equals(type)) {
            return "New invoice created: $" + event.get("amount");
        } else if ("INVOICE_PAID".equals(type)) {
            return "Your invoice has been paid successfully";
        }
        return "Billing update notification";
    }

    private String getLabMessage(Map<String, Object> event) {
        String type = (String) event.get("type");
        if ("LAB_RESULT_READY".equals(type)) {
            return "Your " + event.get("testType") + " results are ready";
        } else if ("LAB_REQUEST_CREATED".equals(type)) {
            return "Your lab request for " + event.get("testType") + " has been received";
        }
        return "Lab update notification";
    }
}
