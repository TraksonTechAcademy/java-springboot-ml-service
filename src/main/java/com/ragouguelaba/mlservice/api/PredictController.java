package com.ragouguelaba.mlservice.api;

import com.ragouguelaba.mlservice.dto.PredictRequest;
import com.ragouguelaba.mlservice.dto.PredictResponse;
import com.ragouguelaba.mlservice.service.InferenceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class PredictController {

    private final InferenceService inferenceService;

    public PredictController(InferenceService inferenceService) {
        this.inferenceService = inferenceService;
    }

    @PostMapping("/predict")
    public ResponseEntity<PredictResponse> predict(@Valid @RequestBody PredictRequest req) {
        return ResponseEntity.ok(inferenceService.predict(req));
    }
}
