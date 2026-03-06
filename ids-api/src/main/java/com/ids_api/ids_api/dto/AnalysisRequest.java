package com.ids_api.ids_api.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.*;

@Data
public class AnalysisRequest {
    // Option A: raw array (must be exactly 78)
    private List<Double> features;

    // Option B: named features (recommended — order-safe)
    private Map<String, Double> featureDict;

    private String sourceIp;
}