package com.ids_api.ids_api.service;

import com.ids_api.ids_api.dto.AnalysisRequest;
import com.ids_api.ids_api.dto.FlaskPredictionResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
public class FlaskClientService {
    @Value("${flask.service.url}")
    private String flaskUrl;
    private final RestTemplate restTemplate = new RestTemplate();

    public FlaskPredictionResponse predict(AnalysisRequest req) {
        Map<String, Object> body = new HashMap<>();

        if (req.getFeatureDict() != null && !req.getFeatureDict().isEmpty()) {
            body.put("feature_dict", req.getFeatureDict());
        } else {
            body.put("features", req.getFeatures());
        }

        return restTemplate.postForObject(
                flaskUrl + "/predict", body, FlaskPredictionResponse.class);
    }
}
