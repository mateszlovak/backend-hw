package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.exception.SensorNameNotUniqueException;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SensorService {

  private static final Logger log = LoggerFactory.getLogger(SensorService.class);
  private final SensorRepository sensorRepository;

  public SensorService(SensorRepository sensorRepository) {
    this.sensorRepository = sensorRepository;
  }

  public Sensor saveSensor(SensorDto sensorDto) {
    validateUniqueName(sensorDto.name());

    Sensor savedSensor = sensorRepository.save(new Sensor(
        sensorDto.name(),
        sensorDto.type()
    ));
    log.info("Saved sensor {}", savedSensor.getId());

    return savedSensor;
  }

  private void validateUniqueName(String sensorName) {
    if (sensorRepository.existsByName(sensorName)) {
      log.debug("Sensor name {} already exists", sensorName);
      throw new SensorNameNotUniqueException(sensorName);
    }
  }
}
