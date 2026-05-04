package com.example.demo.weather.controller.requestDto;

import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.Length;

public record RegisterSensorRequest(
    @NotNull(message = "guid is a mandatory field")
    @Length(min = 10, message = "guid must be at least 10 characters")
    String guid,
    @NotNull(message = "country is a mandatory field")
    String country,
    @NotNull(message = "cityName is a mandatory field")
    String cityName
) {
}
