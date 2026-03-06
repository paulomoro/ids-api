package com.ids_api.ids_api.dto;

import lombok.Data;

@Data
public class FlaskPredictionResponse {
    private Integer prediction;
    private String label;
    private Double confidence;
}
