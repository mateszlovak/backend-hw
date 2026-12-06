package com.aldisued.iot.monitoring.entity;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public enum SensorType {
    ATMOSPHERIC_PRESSURE("ATMOSPHERIC_PRESSURE"),
    TEMPERATURE("TEMPERATURE"),
    HUMIDITY("HUMIDITY");

    private final String dbCode;

    SensorType(String dbCode) {
        this.dbCode = dbCode;
    }

    public String getDbCode() {
        return this.dbCode;
    }

    private static final Map<String, SensorType> BY_CODE =
    Arrays.stream(values()).collect(Collectors.toMap(SensorType::getDbCode, s -> s));

    public static SensorType fromDbCode(String dbCode) {
      SensorType s = BY_CODE.get(dbCode);

      if(s == null) throw new IllegalArgumentException("DbCode %s can not be mapped to SensorType".formatted(dbCode));

      return s;
    }
}
