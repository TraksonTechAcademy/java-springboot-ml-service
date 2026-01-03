package com.ragouguelaba.mlservice.dto;

import java.time.Instant;
import java.util.Map;

public record PredictResponse(
        String requestId,
        String modelName,
        double score,
        String label,
        Instant timestamp,
        Map<String, Object> metadata
) {}
