package com.example.consumer.dto;

import com.fasterxml.jackson.databind.JsonNode;
import lombok.*;
import java.util.List;
import java.util.Map;

@Data @Builder @NoArgsConstructor @AllArgsConstructor
public class MPSubmitRequestDto {
    private String id;                      // use "id" in JSON (or add @JsonAlias("_id") if needed)
    private String type;

    private JsonNode complianceMetadata;
    private Map<String, Object> complianceMetadataMap;

    private JsonNode additionalAttributes;
    private Map<String, Object> additionalAttributesMap;

    private List<MPDocumentRequestDto> documents;
    private String modifiedBy;
}
