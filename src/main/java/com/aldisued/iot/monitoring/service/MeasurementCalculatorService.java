package com.aldisued.iot.monitoring.service;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class MeasurementCalculatorService {

  public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {
    if (deviation > 1.0 || deviation < 0.0) {
      throw new IllegalArgumentException("Deviation outside the range [0.0, 1.0]");
    }

    double average = values.stream()
        .filter(Objects::nonNull)
        .mapToDouble(Double::doubleValue)
        .average()
        .orElse(0);

    double maxDistance = average * deviation;

    return values.stream()
        .filter(val -> Math.abs(average - val) <= maxDistance)
        .toList();
  }

}
