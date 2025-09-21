package com.example.consumer.dto;

import lombok.*;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BulkEnvelope {
    private String parentId;
    private String action;                  // e.g., SUBMIT
    private List<MPSubmitRequestDto> items; // children
}
