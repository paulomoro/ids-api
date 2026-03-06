package com.ids_api.ids_api.service;

import com.ids_api.ids_api.dto.AnalysisRequest;
import com.ids_api.ids_api.dto.AnalysisResponse;
import com.ids_api.ids_api.dto.FlaskPredictionResponse;
import com.ids_api.ids_api.model.AnalysisLog;
import com.ids_api.ids_api.repository.AnalysisLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class AnalysisService {
    private final FlaskClientService flaskClient;
    private final AnalysisLogRepository repo;

    public AnalysisResponse analyze(AnalysisRequest req, String userId) {
        FlaskPredictionResponse flask = flaskClient.predict(req);

        AnalysisLog log = AnalysisLog.builder()
                .userId(userId)
                .timestamp(LocalDateTime.now())
                .inputFeatures(req.getFeatureDict() != null
                        ? req.getFeatureDict().toString()
                        : req.getFeatures().toString())
                .prediction(flask.getPrediction())
                .confidence(flask.getConfidence())
                .label(flask.getLabel())
                .ipAddress(req.getSourceIp())
                .build();
        log = repo.save(log);

        String msg = flask.getPrediction() == 1
                ? String.format("⚠️ Attack detected — confidence %.0f%%", flask.getConfidence() * 100)
                : String.format("✅ Benign traffic — confidence %.0f%%", flask.getConfidence() * 100);

        return AnalysisResponse.builder()
                .id(log.getId()).timestamp(log.getTimestamp())
                .prediction(flask.getPrediction()).label(flask.getLabel())
                .confidence(flask.getConfidence()).message(msg)
                .build();
    }
}