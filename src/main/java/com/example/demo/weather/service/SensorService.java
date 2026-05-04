package com.example.demo.weather.service;

import com.example.demo.weather.entity.Sensor;
import com.example.demo.weather.exception.SensorAlreadyExists;
import com.example.demo.weather.repository.SensorRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    public Optional<Sensor> get(String guid) {
        return sensorRepository.findById(guid);
    }

    public List<Sensor> findAll() {
        return sensorRepository.findAll();
    }

    public List<Sensor> list(List<String> guids) {
        return sensorRepository.findAllById(guids);
    }

    public void register(String guid, String country, String city) {
        if (!sensorRepository.existsById(guid)) {
            sensorRepository.save(new Sensor(guid, country, city));
        } else {
            throw new SensorAlreadyExists(guid);
        }
    }
}
