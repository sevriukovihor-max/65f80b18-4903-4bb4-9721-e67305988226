package com.example.demo.weather.mapper;

import com.example.demo.weather.controller.responseDto.SensorMetricsResponse;
import com.example.demo.weather.controller.responseDto.SensorResponse;
import com.example.demo.weather.entity.Sensor;
import com.example.demo.weather.entity.SensorMetrics;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface SensorMapper {

    SensorResponse toResponse(Sensor sensor);

    List<SensorResponse> toResponseList(List<Sensor> sensors);

    SensorMetricsResponse toMetricsResponse(SensorMetrics metrics);

    List<SensorMetricsResponse> toMetricsResponseList(List<SensorMetrics> metricsList);
}
