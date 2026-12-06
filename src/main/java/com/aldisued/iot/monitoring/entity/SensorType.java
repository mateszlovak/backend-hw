package com.aldisued.iot.monitoring.entity;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum SensorType {
  ATMOSPHERIC_PRESSURE("ATMOSPHERIC_PRESSURE", 950.0, 1050.0),
  TEMPERATURE("TEMPERATURE", -20.0, 40.0),
  HUMIDITY("HUMIDITY", Double.NEGATIVE_INFINITY, 90.0);

  private final String dbCode;
  private final double min;
  private final double max;

  SensorType(String dbCode, double min, double max) {
    this.dbCode = dbCode;
    this.min = min;
    this.max = max;
  }

  public String getDbCode() {
    return this.dbCode;
  }

  private static final Map<String, SensorType> BY_CODE =
      Arrays.stream(values()).collect(Collectors.toMap(SensorType::getDbCode, s -> s));

  public static SensorType fromDbCode(String dbCode) {
    SensorType s = BY_CODE.get(dbCode);

    if (s == null) {
      throw new IllegalArgumentException("DbCode %s can not be mapped to SensorType".formatted(dbCode));
    }

    return s;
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
