package com.sensibo.platform.u20241a290.registry.domain.model.valueobjects;

import java.util.Objects;

/**
 * Value object representing the MAC address of a device. The value is mandatory and must follow
 * the standard hexadecimal MAC address format (for example AA:BB:CC:DD:EE:FF).
 *
 * @param value the MAC address string value
 * @author Incognito
 */
public record MacAddress(String value) {

    private static final String MAC_REGEX = "^([0-9A-Fa-f]{2}:){5}[0-9A-Fa-f]{2}$";

    public MacAddress {
        if (Objects.isNull(value) || value.isBlank()) {
            throw new IllegalArgumentException("[MacAddress] value cannot be null or blank");
        }
        if (!value.matches(MAC_REGEX)) {
            throw new IllegalArgumentException("[MacAddress] Invalid MAC address format. Expected AA:BB:CC:DD:EE:FF");
        }
    }

    /**
     * Default constructor required by JPA.
     */
    public MacAddress() {
        this(null);
    }
}
