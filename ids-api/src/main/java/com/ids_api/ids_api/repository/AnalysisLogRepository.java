package com.ids_api.ids_api.repository;

import com.ids_api.ids_api.model.AnalysisLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AnalysisLogRepository extends JpaRepository<AnalysisLog, Long> {
    List<AnalysisLog> findByUserIdOrderByTimestampDesc(String userId);
}