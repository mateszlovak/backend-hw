package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SensorReadingService {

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
    Double sensorValue = sensorReadingDto.value();
    Sensor sensor = sensorRepository.findById(sensorReadingDto.sensorId()).orElseThrow(() -> new SensorNotFoundException(sensorReadingDto.sensorId()));
    SensorType type = sensor.getType();

    if (!type.isInSafeRange(sensorValue)) {
      Alert alert = new Alert(type.outOfRangeMessage(sensorValue), sensorReadingDto.timestamp(), sensor);
      alertService.createAlert(alert);
    }
    return sensorReadingRepository.save(new SensorReading(
        sensorValue,
        sensorReadingDto.timestamp(),
        sensor
    ));
  }

}
