package com.example.demo.weather.controller;

import com.example.demo.weather.controller.requestDto.CreateMetricRequest;
import com.example.demo.weather.controller.requestDto.DateRangeRequest;
import com.example.demo.weather.controller.responseDto.AverageMetricResponse;
import com.example.demo.weather.controller.responseDto.GroupedAverageMetricResponse;
import com.example.demo.weather.controller.responseDto.SensorMetricsResponse;
import com.example.demo.weather.mapper.SensorMapper;
import com.example.demo.weather.service.SensorMetricsService;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/metrics")
public class SensorMetricsController {

    private final SensorMetricsService metricsService;
    private final SensorMapper sensorMapper;

    public SensorMetricsController(SensorMetricsService metricsService, SensorMapper sensorMapper) {
        this.metricsService = metricsService;
        this.sensorMapper = sensorMapper;
    }

    @PostMapping
    public ResponseEntity<SensorMetricsResponse> createMetric(@Validated @RequestBody CreateMetricRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.CREATED)
                .body(sensorMapper.toMetricsResponse(
                    metricsService.create(request.guid(), request.temperature(), request.humidity())
                ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{guid}")
    public ResponseEntity<List<SensorMetricsResponse>> getMetrics(@PathVariable String guid) {
        return ResponseEntity.ok(sensorMapper.toMetricsResponseList(metricsService.getMetricsBySensor(guid)));
    }

    @PostMapping("/range")
    public ResponseEntity<List<SensorMetricsResponse>> getMetricsByDateRange(
        @Validated @RequestBody DateRangeRequest request) {
        try {
            List<SensorMetricsResponse> response = sensorMapper.toMetricsResponseList(
                metricsService.getMetricsByDateRange(
                    request.guid(),
                    request.startDate(),
                    request.endDate()
                )
            );
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @GetMapping("/avg/humidity/{guid}")
    public ResponseEntity<AverageMetricResponse> getAvgHumidity(@PathVariable String guid) {
        return ResponseEntity.ok(new AverageMetricResponse(metricsService.getAverageHumidityPerSensor(guid)));
    }

    @GetMapping("/avg/temperature/{guid}")
    public ResponseEntity<AverageMetricResponse> getAvgTemperature(@PathVariable String guid) {
        return ResponseEntity.ok(new AverageMetricResponse(metricsService.getAverageTemperaturePerSensor(guid)));
    }

    @GetMapping("/avg/humidity")
    public ResponseEntity<GroupedAverageMetricResponse> getAvgHumidity() {
        return ResponseEntity.ok(new GroupedAverageMetricResponse(metricsService.getAverageHumidity()));
    }

    @GetMapping("/avg/temperature")
    public ResponseEntity<GroupedAverageMetricResponse> getAvgTemperature() {
        return ResponseEntity.ok(new GroupedAverageMetricResponse(metricsService.getAverageTemperature()));
    }
}
