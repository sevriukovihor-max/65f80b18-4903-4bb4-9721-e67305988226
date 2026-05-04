package com.example.demo.weather.repository;

import com.example.demo.weather.entity.SensorMetrics;
import com.example.demo.weather.repository.dto.AverageMetricMapping;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface SensorMetricsRepository extends JpaRepository<SensorMetrics, Long> {

    @Query("""
            SELECT sm FROM SensorMetrics sm WHERE sm.sensor.guid = :guid
            AND sm.recordedAt BETWEEN :startDate AND :endDate
            ORDER BY sm.recordedAt DESC""")
    List<SensorMetrics> findBySensorIdAndDateRange(
        @Param("guid") String guid,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );

    @Query("""
            SELECT sm FROM SensorMetrics sm WHERE sm.sensor.guid = :guid
            ORDER BY sm.recordedAt DESC LIMIT 1""")
    SensorMetrics findLatestBySensorId(@Param("sensorId") String guid);

    @Query("SELECT avg(sm.humidity) FROM SensorMetrics sm WHERE sm.sensor.guid = :guid")
    Double findAvgHumidityPerSensor(String guid);

    @Query("SELECT avg(sm.temperature) FROM SensorMetrics sm WHERE sm.sensor.guid = :guid")
    Double findAvgTemperaturePerSensor(String guid);

    @Query("""
            SELECT new com.example.demo.weather.repository.dto.AverageMetricMapping(
                sm.sensor.guid,
                avg(sm.humidity)
            ) AS avg FROM SensorMetrics sm GROUP BY sm.sensor.guid""")
    List<AverageMetricMapping> findAvgHumidity();

    @Query("""
            SELECT new com.example.demo.weather.repository.dto.AverageMetricMapping(
                sm.sensor.guid,
                avg(sm.temperature)
            ) AS avg FROM SensorMetrics sm GROUP BY sm.sensor.guid""")
    List<AverageMetricMapping> findAvgTemperature();

}
