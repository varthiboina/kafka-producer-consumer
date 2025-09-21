package com.example.consumer.service;

import com.example.consumer.dto.MPSubmitRequestDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Service;

import java.util.Map;

import static org.springframework.kafka.support.KafkaHeaders.RECEIVED_PARTITION;
import static org.springframework.kafka.support.KafkaHeaders.OFFSET;
// ...imports...
import org.springframework.beans.factory.annotation.Value;
// add imports
import com.example.consumer.dto.ResultEvent;
import org.springframework.kafka.core.KafkaTemplate;

@Service
public class BulkConsumer {
    private final ObjectMapper mapper = new ObjectMapper();
    private final DocumentService documentService;
    private final KafkaTemplate<String, ResultEvent> resultTemplate;

    @Value("${app.topic.out}")
    private String outbound;

    public BulkConsumer(DocumentService documentService,
                        KafkaTemplate<String, ResultEvent> resultTemplate) {
        this.documentService = documentService;
        this.resultTemplate = resultTemplate;
    }

    @KafkaListener(topics = "${app.topic.in}", containerFactory = "kafkaListenerContainerFactory")
    public void consume(MPSubmitRequestDto msg,
                        @Header(RECEIVED_PARTITION) int partition,
                        @Header(OFFSET) long offset) {

        if (msg.getComplianceMetadata() != null) {
            msg.setComplianceMetadataMap(mapper.convertValue(msg.getComplianceMetadata(), Map.class));
        }
        if (msg.getAdditionalAttributes() != null) {
            msg.setAdditionalAttributesMap(mapper.convertValue(msg.getAdditionalAttributes(), Map.class));
        }

        try {
            String result = documentService.submitWorkflowDocument(msg, "SUBMIT");
            System.out.printf("Processed id=%s -> %s (p=%d@%d)%n", msg.getId(), result, partition, offset);

            // Publish SUCCESS result
            ResultEvent event = ResultEvent.builder()
                    .id(msg.getId())
                    .status("SUCCESS")
                    .reason("processed")
                    .build();
            resultTemplate.send(outbound, msg.getId(), event);

        } catch (Exception ex) {
            System.out.printf("Failed id=%s : %s%n", msg.getId(), ex.getMessage());

            // Publish FAILED result
            ResultEvent event = ResultEvent.builder()
                    .id(msg.getId())
                    .status("FAILED")
                    .reason(ex.getMessage())
                    .build();
            resultTemplate.send(outbound, msg.getId(), event);
        }
    }
}
