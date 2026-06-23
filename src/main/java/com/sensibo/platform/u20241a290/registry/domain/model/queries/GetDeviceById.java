package com.sensibo.platform.u20241a290.registry.domain.model.queries;

/**
 * Query that requests a device by its identifier.
 *
 * @param deviceId the device identifier
 * @author Incognito
 */
public record GetDeviceById(Long deviceId) {
    public GetDeviceById {
        if (deviceId == null) {
            throw new IllegalArgumentException("deviceId cannot be null");
        }
        if (deviceId < 0) {
            throw new IllegalArgumentException("deviceId cannot be negative");
        }
    }
}
