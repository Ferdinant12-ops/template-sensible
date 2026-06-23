package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.converters;

import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA attribute converter that maps the SerialNumber value object to a String database column.
 *
 * @author Incognito
 */
@Converter(autoApply = true)
public class SerialNumberPersistenceConverter implements AttributeConverter<SerialNumber, String> {

    @Override
    public String convertToDatabaseColumn(SerialNumber attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public SerialNumber convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new SerialNumber(dbData);
    }
}
