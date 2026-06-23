package com.sensibo.platform.u20241a290.registry.interfaces.rest.resources;

import java.time.LocalDate;

/**
 * Request resource used to register a new device. The id and serial number are not provided by
 * the client because they are auto-generated when the device information is stored.
 *
 * @param userId           the owner identifier
 * @param deviceType       the device type name, matching one of the supported device types
 * @param modelName        the device model name
 * @param macAddress       the device MAC address
 * @param firmwareVersion  the device firmware version
 * @param installationDate the installation date
 * @param roomLocation     the room where the device is installed
 * @author Incognito
 */
public record CreateDeviceResource(Long userId, String deviceType, String modelName,
                                   String macAddress, String firmwareVersion, LocalDate installationDate,
                                   String roomLocation) {

    public CreateDeviceResource {
        if (userId == null) {
            throw new IllegalArgumentException("userId cannot be null");
        }
        if (deviceType == null || deviceType.isBlank()) {
            throw new IllegalArgumentException("deviceType cannot be null or blank");
        }
        if (modelName == null || modelName.isBlank()) {
            throw new IllegalArgumentException("modelName cannot be null or blank");
        }
        if (macAddress == null || macAddress.isBlank()) {
            throw new IllegalArgumentException("macAddress cannot be null or blank");
        }
        if (firmwareVersion == null || firmwareVersion.isBlank()) {
            throw new IllegalArgumentException("firmwareVersion cannot be null or blank");
        }
        if (installationDate == null) {
            throw new IllegalArgumentException("installationDate cannot be null");
        }
        if (roomLocation == null || roomLocation.isBlank()) {
            throw new IllegalArgumentException("roomLocation cannot be null or blank");
        }
    }
}
