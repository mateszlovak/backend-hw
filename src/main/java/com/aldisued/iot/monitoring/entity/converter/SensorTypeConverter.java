package com.aldisued.iot.monitoring.entity.converter;

import com.aldisued.iot.monitoring.entity.SensorType;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class SensorTypeConverter implements AttributeConverter<SensorType, String> {

    @Override
    public String convertToDatabaseColumn(SensorType attribute) {
        return attribute == null ? null : attribute.getDbCode();
    }

    @Override
    public SensorType convertToEntityAttribute(String dbCode) {
        return dbCode == null ? null : SensorType.fromDbCode(dbCode) ;
    }
}
