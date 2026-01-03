package com.ragouguelaba.mlservice.dto;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record PredictRequest(
        @NotNull @NotEmpty @Size(min = 1, max = 2048) List<Double> features,
        String requestId
) {}
