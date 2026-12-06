package com.aldisued.iot.monitoring.exception;

import java.util.UUID;

public class SensorNotFoundException extends RuntimeException {
  public SensorNotFoundException(UUID id) {
    super("Sensor not found with id: " + id);
  }
}
