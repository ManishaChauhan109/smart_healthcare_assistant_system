package com.hospital.hms.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic billingEventsTopic() {
        return TopicBuilder.name("billing-events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic labEventsTopic() {
        return TopicBuilder.name("lab-events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic notificationsTopic() {
        return TopicBuilder.name("notifications-topic")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
