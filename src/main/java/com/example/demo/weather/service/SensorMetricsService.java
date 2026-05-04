package com.example.demo.weather.service;

import com.example.demo.weather.entity.Sensor;
import com.example.demo.weather.entity.SensorMetrics;
import com.example.demo.weather.repository.dto.AverageMetricMapping;
import com.example.demo.weather.repository.SensorMetricsRepository;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Collections;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SensorMetricsService {

    private static final long MIN_DAYS = 1;
    private static final long MAX_DAYS = 31;

    private final SensorMetricsRepository metricsRepository;
    private final SensorService sensorService;

    public SensorMetricsService(SensorMetricsRepository metricsRepository,
                                SensorService sensorService) {
        this.metricsRepository = metricsRepository;
        this.sensorService = sensorService;
    }

    public List<SensorMetrics> getMetricsByDateRange(String guid, LocalDateTime startDate, LocalDateTime endDate) {
        if (startDate == null || endDate == null) {
            return List.of(metricsRepository.findLatestBySensorId(guid));
        }

        long daysBetween = ChronoUnit.DAYS.between(startDate, endDate);
        if (daysBetween < MIN_DAYS) {
            throw new IllegalArgumentException("Date range must be at least 1 day");
        }
        if (daysBetween > MAX_DAYS) {
            throw new IllegalArgumentException("Date range cannot exceed 1 month (31 days)");
        }
        if (startDate.isAfter(endDate)) {
            throw new IllegalArgumentException("Start date must be before end date");
        }

        return metricsRepository.findBySensorIdAndDateRange(guid, startDate, endDate);
    }

    public Double getAverageHumidityPerSensor(String guid) {
        return metricsRepository.findAvgHumidityPerSensor(guid);
    }

    public Double getAverageTemperaturePerSensor(String guid) {
        return metricsRepository.findAvgTemperaturePerSensor(guid);
    }

    public List<AverageMetricMapping> getAverageHumidity() {
        return metricsRepository.findAvgHumidity();
    }

    public List<AverageMetricMapping> getAverageTemperature() {
        return metricsRepository.findAvgTemperature();
    }

    public SensorMetrics create(String guid, Double temperature, Double humidity) {
        Sensor sensor = sensorService.get(guid)
            .orElseThrow(() -> new IllegalArgumentException("Sensor not found: " + guid));
        SensorMetrics metrics = new SensorMetrics();
        metrics.setSensor(sensor);
        metrics.setTemperature(temperature);
        metrics.setHumidity(humidity);
        return metricsRepository.save(metrics);
    }

    public List<SensorMetrics> getMetricsBySensor(String guid) {
        return sensorService.get(guid).map(Sensor::getMetrics)
                            .orElse(Collections.emptyList());
    }
}
