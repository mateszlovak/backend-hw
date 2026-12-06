package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.exception.AlertNotFoundException;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AlertService {

  private static final Logger log = LoggerFactory.getLogger(AlertService.class);
  private final AlertRepository alertRepository;
  private final SensorRepository sensorRepository;
  private final KafkaTemplate<String, AlertDto> kafkaTemplate;

  public AlertService(AlertRepository alertRepository, SensorRepository sensorRepository,
      KafkaTemplate<String, AlertDto> kafkaTemplate) {
    this.alertRepository = alertRepository;
    this.sensorRepository = sensorRepository;
    this.kafkaTemplate = kafkaTemplate;
  }

  public Alert saveAlert(AlertDto alertDto) {
    UUID sensorId = alertDto.sensorId();
    Sensor sensor = sensorRepository.findById(sensorId).orElseThrow(() -> new SensorNotFoundException(sensorId));

    Alert alert = new Alert(alertDto.message(), alertDto.timestamp(), sensor);
    Alert saved = this.createAlert(alert);

    kafkaTemplate.send("alerts", alertDto);

    return saved;
  }

  public Alert createAlert(Alert alert) {
    Alert savedAlert = this.alertRepository.save(alert);
    log.info("Saved alert {} for sensor {}: {}", savedAlert.getId(), savedAlert.getSensor().getId(), savedAlert.getMessage());

    return savedAlert;
  }

  public AlertDto findLastAlertBySensorId(UUID sensorId) {
    Alert alert = alertRepository.findFirstBySensorIdOrderByTimestampDesc(sensorId).orElseThrow(() -> new AlertNotFoundException(sensorId));

    return new AlertDto(sensorId, alert.getMessage(), alert.getTimestamp());
  }
}
