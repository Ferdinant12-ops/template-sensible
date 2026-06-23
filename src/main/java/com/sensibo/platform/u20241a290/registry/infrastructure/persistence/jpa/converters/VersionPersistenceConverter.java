package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.converters;

import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.Version;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA attribute converter that maps the Version value object to a String database column.
 *
 * @author Incognito
 */
@Converter(autoApply = true)
public class VersionPersistenceConverter implements AttributeConverter<Version, String> {

    @Override
    public String convertToDatabaseColumn(Version attribute) {
        return attribute == null ? null : attribute.value();
    }

    @Override
    public Version convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new Version(dbData);
    }
}
