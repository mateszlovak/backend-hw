package com.aldisued.iot.monitoring.exception;

public class SensorNameNotUniqueException extends RuntimeException {
  public SensorNameNotUniqueException(String name) {
    super("Sensor name must be unique: " + name);
  }
}
