package com.example.producer.controller;

import com.example.producer.dto.MPSubmitRequestDto;
import com.example.producer.service.BulkSender;
import com.example.producer.dto.BulkEnvelope;

import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/produce")
public class ProducerController {

    private final BulkSender bulkSender;

    public ProducerController(BulkSender bulkSender) {
        this.bulkSender = bulkSender;
    }

    @PostMapping
    public String produce(@RequestBody MPSubmitRequestDto request) {
        bulkSender.send(request.getId(), request);
        return "Sent message with id=" + request.getId();
    }

    @PostMapping("/bulk")
    public String produceBulk(@RequestBody BulkEnvelope envelope) {
        // Use parentId as the Kafka key so a batch lands on the same partition (optional but helpful)
        bulkSender.send(envelope.getParentId(), envelope);
        int count = envelope.getItems() == null ? 0 : envelope.getItems().size();
        return "Sent bulk parentId=" + envelope.getParentId() + " items=" + count;
    }

}
