package com.example.demo.weather.controller.requestDto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import org.hibernate.validator.constraints.Length;

public record DateRangeRequest(
    @NotNull(message = "guid is a mandatory field")
    @Length(min = 10, message = "guid must be at least 10 characters")
    String guid,
    LocalDateTime startDate,
    LocalDateTime endDate
) {
}
