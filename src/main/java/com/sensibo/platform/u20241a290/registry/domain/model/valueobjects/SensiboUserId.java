package com.sensibo.platform.u20241a290.registry.domain.model.valueobjects;

import java.util.Objects;

/**
 * Value object representing the identifier of the Sensibo user that owns a device.
 * The identifier is mandatory and must be a positive number.
 *
 * @param userId the owner identifier
 * @author Incognito
 */
public record SensiboUserId(Long userId) {

    public SensiboUserId {
        if (Objects.isNull(userId)) {
            throw new IllegalArgumentException("[SensiboUserId] value cannot be null");
        }
        if (userId <= 0) {
            throw new IllegalArgumentException("[SensiboUserId] value must be greater than zero");
        }
    }

    /**
     * Default constructor required by JPA.
     */
    public SensiboUserId() {
        this(null);
    }
}
