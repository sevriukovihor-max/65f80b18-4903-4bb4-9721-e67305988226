package com.example.demo.weather.controller.responseDto;

import com.example.demo.weather.repository.dto.AverageMetricMapping;
import java.util.List;

public record GroupedAverageMetricResponse(List<AverageMetricMapping> avgMetrics) {
}
