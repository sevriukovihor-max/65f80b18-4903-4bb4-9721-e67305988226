package com.example.demo.weather.controller;

import com.example.demo.weather.controller.requestDto.ListSensorsRequest;
import com.example.demo.weather.controller.requestDto.RegisterSensorRequest;
import com.example.demo.weather.controller.responseDto.SensorResponse;
import com.example.demo.weather.mapper.SensorMapper;
import com.example.demo.weather.service.SensorService;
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
@RequestMapping("/sensor")
public class SensorController {

    private final SensorService sensorService;
    private final SensorMapper sensorMapper;

    public SensorController(SensorService sensorService, SensorMapper sensorMapper) {
        this.sensorService = sensorService;
        this.sensorMapper = sensorMapper;
    }

    @GetMapping("/{guid}")
    public ResponseEntity<SensorResponse> getSensor(@PathVariable String guid) {
        return sensorService.get(guid)
            .map(sensorMapper::toResponse)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    public ResponseEntity<List<SensorResponse>> findAllSensors() {
        List<SensorResponse> response = sensorMapper.toResponseList(sensorService.findAll());
        return ResponseEntity.ok(response);
    }

    @PostMapping("/list")
    public ResponseEntity<List<SensorResponse>> listSensors(@Validated @RequestBody ListSensorsRequest request) {
        List<SensorResponse> response = sensorMapper.toResponseList(sensorService.list(request.guids()));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/registration")
    public ResponseEntity<String> register(@Validated @RequestBody RegisterSensorRequest registerSensorRequest) {
        sensorService.register(registerSensorRequest.guid(), registerSensorRequest.country(), registerSensorRequest.cityName());
        return ResponseEntity.status(HttpStatus.CREATED).body("ok");
    }

}
