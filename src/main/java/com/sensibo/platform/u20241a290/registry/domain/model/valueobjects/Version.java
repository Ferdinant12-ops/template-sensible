package com.sensibo.platform.u20241a290.registry.domain.model.valueobjects;

import java.util.Objects;

/**
 * Value object representing the firmware version of a device. The value is mandatory and must
 * follow a dotted numeric format (for example 2.1.0).
 *
 * @param value the version string value
 * @author Incognito
 */
public record Version(String value) {

    private static final String VERSION_REGEX = "^\\d+\\.\\d+\\.\\d+$";

    public Version {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException("[Version] value cannot be null or blank");
        }
        if (!value.matches(VERSION_REGEX)) {
            throw new IllegalArgumentException("[Version] Invalid version format. Expected X.Y.Z");
        }
    }

    /**
     * Default constructor required by JPA.
     */
    public Version() {
        this(null);
    }
}
