package com.example.producer.service;

import com.example.producer.dto.MPSubmitRequestDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class BulkSender {
    private final KafkaTemplate<String, Object> template;   // <-- Object
    private final String topic;

    public BulkSender(KafkaTemplate<String, Object> template,
                      @Value("${app.topic}") String topic) {
        this.template = template;
        this.topic = topic;
    }

    public void send(String key, Object payload) {          // <-- Object
        template.send(topic, key, payload);
    }
}

