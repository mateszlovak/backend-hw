package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SensorReadingService {

  private static final Logger log = LoggerFactory.getLogger(SensorReadingService.class);
  private final SensorReadingRepository sensorReadingRepository;
  private final AlertService alertService;
  private final SensorRepository sensorRepository;

  public SensorReadingService(SensorReadingRepository sensorReadingRepository,
                              SensorRepository sensorRepository,
                              AlertService alertService) {
    this.sensorReadingRepository = sensorReadingRepository;
    this.sensorRepository = sensorRepository;
    this.alertService = alertService;
  }

  @Transactional
  public SensorReading saveSensorReading(SensorReadingDto sensorReadingDto) {
    Sensor sensor = sensorRepository.findById(sensorReadingDto.sensorId())
        .orElseThrow(() -> new SensorNotFoundException(sensorReadingDto.sensorId()));

    Double sensorValue = sensorReadingDto.value();
    SensorType type = sensor.getType();

    if (!type.isInSafeRange(sensorValue)) {
      String message = type.outOfRangeMessage(sensorValue);
      Alert alert = new Alert(message, sensorReadingDto.timestamp(), sensor);

      alertService.createAlert(alert);
    }

    SensorReading savedReading = sensorReadingRepository.save(new SensorReading(
        sensorValue,
        sensorReadingDto.timestamp(),
        sensor
    ));
    log.debug("Saved sensorReading {} for sensor {}", savedReading.getId(), sensor.getId());

    return savedReading;
  }

}
