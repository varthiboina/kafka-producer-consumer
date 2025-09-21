package com.example.consumer.dto;

import lombok.*;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MPDocumentRequestDto {
    private String docId;
    private String docType;
}
