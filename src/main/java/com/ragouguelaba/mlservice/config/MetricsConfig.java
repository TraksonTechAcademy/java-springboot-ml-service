package com.ragouguelaba.mlservice.config;

import io.micrometer.core.instrument.config.MeterFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MetricsConfig {
    @Bean
    MeterFilter commonTags() {
        return MeterFilter.commonTags("service", "ml-service");
    }
}
