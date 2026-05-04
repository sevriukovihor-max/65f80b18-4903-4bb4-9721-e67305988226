package com.example.demo.weather.controller.responseDto;

import java.time.LocalDateTime;

public record SensorMetricsResponse(
    Long id,
    Double temperature,
    Double humidity,
    LocalDateTime recordedAt
) {
}
