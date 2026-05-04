package com.example.demo.weather.controller.requestDto;

import java.util.List;

public record ListSensorsRequest(List<String> guids) {
}
