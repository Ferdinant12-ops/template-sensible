package com.sensibo.platform.u20241a290.registry.domain.model.commands;

import java.time.LocalDate;

/**
 * Command that carries the data required to register a new device in the platform.
 * Enforces the domain business rules related to mandatory fields, model name length and
 * installation date.
 *
 * @param userId           the owner identifier
 * @param deviceType       the device type name
 * @param modelName        the device model name
 * @param serialNumber     the auto-generated serial number
 * @param macAddress       the device MAC address
 * @param firmwareVersion  the device firmware version
 * @param installationDate the installation date
 * @param roomLocation     the room where the device is installed
 * @author Incognito
 */
public record CreateDeviceCommand(Long userId, String deviceType, String modelName, String serialNumber,
                                  String macAddress, String firmwareVersion, LocalDate installationDate,
                                  String roomLocation) {
    public CreateDeviceCommand {
        if (userId == null) {
            throw new IllegalArgumentException("userId cannot be null");
        }
        if (deviceType == null || deviceType.isBlank()) {
            throw new IllegalArgumentException("deviceType cannot be null or blank");
        }
        if (modelName == null || modelName.isBlank()) {
            throw new IllegalArgumentException("modelName cannot be null or blank");
        }
        if (modelName.length() > 50) {
            throw new IllegalArgumentException("modelName cannot exceed 50 characters");
        }
        if (serialNumber == null) {
            throw new IllegalArgumentException("serialNumber cannot be null");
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
        if (installationDate.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("installationDate cannot be after the current date");
        }
        if (roomLocation == null || roomLocation.isBlank()) {
            throw new IllegalArgumentException("roomLocation cannot be null or blank");
        }
    }
}
