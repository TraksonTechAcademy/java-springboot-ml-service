package com.ragouguelaba.mlservice.service.model;

import java.util.List;

public interface ModelRunner {
    String name();
    double predictScore(List<Double> features);
}
