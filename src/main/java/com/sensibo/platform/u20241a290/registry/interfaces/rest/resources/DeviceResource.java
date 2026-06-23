package com.sensibo.platform.u20241a290.registry.interfaces.rest.resources;

import java.time.LocalDate;

/**
 * Response resource that exposes the information of a device, including its generated id and the
 * value objects represented as plain strings.
 *
 * @param id               the generated device identifier
 * @param serialNumber     the serial number as a string
 * @param deviceType       the device type name as a string
 * @param modelName        the device model name
 * @param macAddress       the MAC address as a string
 * @param firmwareVersion  the firmware version as a string
 * @param installationDate the installation date
 * @param roomLocation     the room where the device is installed
 * @author Incognito
 */
public record DeviceResource(Long id, String serialNumber, String deviceType, String modelName,
                             String macAddress, String firmwareVersion, LocalDate installationDate,
                             String roomLocation) {
}
