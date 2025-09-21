package com.example.consumer.service;

import com.example.consumer.dto.MPSubmitRequestDto;
import org.springframework.stereotype.Service;

@Service
public class DocumentService {

    public String submitWorkflowDocument(MPSubmitRequestDto request, String action) {
        // Pretend to do work (validate + process)
        if (request.getId() == null || request.getId().isBlank()) {
            throw new IllegalArgumentException("id is required");
        }
        if (request.getType() == null || request.getType().isBlank()) {
            throw new IllegalArgumentException("type is required");
        }
        // You could check required keys in the maps if needed
        return "OK:" + request.getId() + ":" + action;
    }
}
