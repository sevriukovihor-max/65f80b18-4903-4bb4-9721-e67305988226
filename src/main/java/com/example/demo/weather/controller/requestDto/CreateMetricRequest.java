package com.example.demo.weather.controller.requestDto;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record CreateMetricRequest(
    @NotNull(message = "guid is a mandatory field")
    @Length(min = 10, message = "guid must be at least 10 characters")
    String guid,
    Double temperature,
    Double humidity
) {
}
