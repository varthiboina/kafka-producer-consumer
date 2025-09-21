package com.example.producer.dto;

import lombok.*;
import java.util.List;

@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class BulkEnvelope {
    private String parentId;                  // batch id
    private String action;                    // e.g., SUBMIT
    private List<MPSubmitRequestDto> items;   // child records
}
