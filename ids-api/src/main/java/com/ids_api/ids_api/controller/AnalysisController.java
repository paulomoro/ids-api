package com.ids_api.ids_api.controller;

import com.ids_api.ids_api.dto.AnalysisRequest;
import com.ids_api.ids_api.dto.AnalysisResponse;
import com.ids_api.ids_api.model.AnalysisLog;
import com.ids_api.ids_api.service.AnalysisService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class AnalysisController {
    private final AnalysisService analysisService;

    @PostMapping("/analyze")
    public ResponseEntity<AnalysisResponse> analyze(
            @Valid @RequestBody AnalysisRequest request,
            @AuthenticationPrincipal UserDetails userDetails) {
        AnalysisResponse response = analysisService.analyze(request, userDetails.getUsername());
        return ResponseEntity.ok(response);
    }

    @GetMapping("/logs")
    public ResponseEntity<List<AnalysisLog>> getLogs() {
        return ResponseEntity.ok(List.of()); // stub — wire up Day 3
    }
}
