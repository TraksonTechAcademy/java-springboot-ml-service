package com.ragouguelaba.mlservice.service.model;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class StubLinearModelRunner implements ModelRunner {

    private static final double[] W = new double[]{0.4, -0.2, 0.1, 0.05};
    private static final double B = -0.1;

    @Override
    public String name() {
        return "stub-linear-sigmoid-v1";
    }

    @Override
    public double predictScore(List<Double> features) {
        double dot = 0.0;
        int n = Math.min(features.size(), W.length);
        for (int i = 0; i < n; i++) {
            dot += W[i] * features.get(i);
        }
        dot += B;
        return 1.0 / (1.0 + Math.exp(-dot));
    }
}
