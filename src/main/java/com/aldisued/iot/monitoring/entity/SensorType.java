package com.aldisued.iot.monitoring.entity;

public enum SensorType {
  ATMOSPHERIC_PRESSURE(950.0, 1050.0),
  TEMPERATURE(-20.0, 40.0),
  HUMIDITY(Double.NEGATIVE_INFINITY, 90.0);

  private final double min;
  private final double max;

  SensorType(double min, double max) {
    this.min = min;
    this.max = max;
  }

  public boolean isInSafeRange(double reading) {
    return reading >= min && reading <= max;
  }

  public String outOfRangeMessage(Double value) {
    return switch (this) {
      case TEMPERATURE -> "Temperature out of range: " + value;
      case HUMIDITY -> "Humidity too high: " + value;
      case ATMOSPHERIC_PRESSURE -> "Pressure out of range: " + value;
    };
  }
}
