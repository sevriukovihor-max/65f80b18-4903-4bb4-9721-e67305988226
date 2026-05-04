package com.example.demo.weather.exception;

public class SensorAlreadyExists extends RuntimeException {

    public SensorAlreadyExists(String guid) {
        super(String.format("Sensor with guid %s already exists", guid));
    }
}
