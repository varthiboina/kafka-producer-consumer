package com.example.consumer.service;

import com.example.consumer.dto.BulkEnvelope;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import static org.springframework.kafka.support.KafkaHeaders.OFFSET;
import static org.springframework.kafka.support.KafkaHeaders.RECEIVED_PARTITION;

@Service
public class BulkEnvelopeConsumer {
    @KafkaListener(topics = "${app.topic.in}", containerFactory = "kafkaListenerContainerFactory")
    public void consumeBulk(BulkEnvelope envelope,
                            @Header(RECEIVED_PARTITION) int partition,
                            @Header(OFFSET) long offset) {
        int count = envelope.getItems() == null ? 0 : envelope.getItems().size();
        System.out.printf("Received parentId=%s action=%s items=%d (p=%d@%d)%n",
                envelope.getParentId(), envelope.getAction(), count, partition, offset);
    }
}
