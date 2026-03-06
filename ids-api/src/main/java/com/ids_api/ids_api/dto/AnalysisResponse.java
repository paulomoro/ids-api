package com.ids_api.ids_api.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class AnalysisResponse {
    private Long id;
    private LocalDateTime timestamp;
    private Integer prediction;
    private String label;
    private Double confidence;
    private String message;
}
