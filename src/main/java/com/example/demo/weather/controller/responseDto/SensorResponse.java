package com.example.demo.weather.controller.responseDto;

import java.util.List;

public record SensorResponse(
    String guid,
    String country,
    String city,
    List<SensorMetricsResponse> metrics
) {
}
