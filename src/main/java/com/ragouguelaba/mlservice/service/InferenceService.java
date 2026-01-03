package com.ragouguelaba.mlservice.service;

import com.ragouguelaba.mlservice.dto.PredictRequest;
import com.ragouguelaba.mlservice.dto.PredictResponse;
import com.ragouguelaba.mlservice.service.model.ModelRunner;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class InferenceService {

    private final ModelRunner modelRunner;
    private final Counter predictRequests;

    public InferenceService(ModelRunner modelRunner, MeterRegistry registry) {
        this.modelRunner = modelRunner;
        this.predictRequests = registry.counter("ml_predict_requests_total");
    }

    public PredictResponse predict(PredictRequest req) {
        predictRequests.increment();

        String requestId = (req.requestId() == null || req.requestId().isBlank())
                ? UUID.randomUUID().toString()
                : req.requestId();

        double score = modelRunner.predictScore(req.features());
        String label = score >= 0.5 ? "POSITIVE" : "NEGATIVE";

        Map<String, Object> meta = new HashMap<>();
        meta.put("features_dim", req.features().size());
        meta.put("threshold", 0.5);

        return new PredictResponse(requestId, modelRunner.name(), score, label, Instant.now(), meta);
    }
}
