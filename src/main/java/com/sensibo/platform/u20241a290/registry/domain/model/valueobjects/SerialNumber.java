package com.sensibo.platform.u20241a290.registry.domain.model.valueobjects;

import java.util.Objects;
import java.util.UUID;

/**
 * Value object representing the auto-generated serial number of a device, stored as a valid UUID.
 *
 * @param value the UUID string value
 * @author Incognito
 */
public record SerialNumber(String value) {

    private static final String UUID_REGEX = "[a-f0-9]{8}-([a-f0-9]{4}-){3}[a-f0-9]{12}";

    public SerialNumber {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException("[SerialNumber] value cannot be null or blank");
        }
        if (value.length() != 36) {
            throw new IllegalArgumentException("[SerialNumber] must be 36 characters long");
        }
        if (!value.matches(UUID_REGEX)) {
            throw new IllegalArgumentException("[SerialNumber] must be a valid UUID");
        }
    }

    /**
     * Generates a new serial number using a random UUID.
     */
    public SerialNumber() {
        this(UUID.randomUUID().toString());
    }
}
