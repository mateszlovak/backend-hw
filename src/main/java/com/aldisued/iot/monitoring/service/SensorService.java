package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.exception.SensorNameNotUniqueException;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

  private final SensorRepository sensorRepository;

  public SensorService(SensorRepository sensorRepository) {
    this.sensorRepository = sensorRepository;
  }

  public Sensor saveSensor(SensorDto sensor) {
    validateUniqueName(sensor.name());

    return sensorRepository.save(new Sensor(
        sensor.name(),
        sensor.type()
    ));
  }

  private void validateUniqueName(String sensorName) {
    Sensor s = sensorRepository.findByName(sensorName);
    if(s != null ) {
      throw new SensorNameNotUniqueException(sensorName);
    }
  }
}
