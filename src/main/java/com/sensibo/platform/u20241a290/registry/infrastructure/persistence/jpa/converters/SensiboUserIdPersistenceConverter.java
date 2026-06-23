package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.converters;

import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SensiboUserId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA attribute converter that maps the SensiboUserId value object to a Long database column.
 *
 * @author Incognito
 */
@Converter(autoApply = true)
public class SensiboUserIdPersistenceConverter implements AttributeConverter<SensiboUserId, Long> {

    @Override
    public Long convertToDatabaseColumn(SensiboUserId attribute) {
        return attribute == null ? null : attribute.userId();
    }

    @Override
    public SensiboUserId convertToEntityAttribute(Long dbData) {
        return dbData == null ? null : new SensiboUserId(dbData);
    }
}
