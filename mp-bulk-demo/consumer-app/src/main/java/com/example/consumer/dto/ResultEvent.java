package com.example.consumer.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ResultEvent {
    private String id;       // request id
    private String status;   // SUCCESS / FAILED
    private String reason;   // error or info
}
