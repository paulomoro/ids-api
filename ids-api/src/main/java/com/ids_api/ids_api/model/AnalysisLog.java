package com.ids_api.ids_api.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "analysis_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalysisLog {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String userId;
    private LocalDateTime timestamp;
    @Column(columnDefinition = "TEXT")
    private String inputFeatures;
    private Integer prediction;
    private Double confidence;
    private String label;
    private String ipAddress;
}
