package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.assemblers;

import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.entities.DevicePersistenceEntity;

/**
 * Assembler that maps between the Device domain aggregate and its JPA persistence entity.
 *
 * @author Incognito
 */
public final class DevicePersistenceAssembler {

    private DevicePersistenceAssembler() {
    }

    /**
     * Builds a persistence entity from a domain device.
     *
     * @param device the domain device
     * @return the persistence entity
     */
    public static DevicePersistenceEntity toPersistenceFromDomain(Device device) {
        DevicePersistenceEntity entity = new DevicePersistenceEntity();
        entity.setId(device.getId());
        entity.setUserId(device.getUserId());
        entity.setDeviceType(device.getDeviceType());
        entity.setModelName(device.getModelName());
        entity.setSerialNumber(device.getSerialNumber());
        entity.setMacAddress(device.getMacAddress());
        entity.setFirmwareVersion(device.getFirmwareVersion());
        entity.setInstallationDate(device.getInstallationDate());
        entity.setRoomLocation(device.getRoomLocation());
        return entity;
    }

    /**
     * Builds a domain device from a persistence entity.
     *
     * @param entity the persistence entity
     * @return the domain device
     */
    public static Device toDomainFromPersistence(DevicePersistenceEntity entity) {
        Device device = new Device();
        device.setId(entity.getId());
        device.setUserId(entity.getUserId());
        device.setDeviceType(entity.getDeviceType());
        device.setModelName(entity.getModelName());
        device.setSerialNumber(entity.getSerialNumber());
        device.setMacAddress(entity.getMacAddress());
        device.setFirmwareVersion(entity.getFirmwareVersion());
        device.setInstallationDate(entity.getInstallationDate());
        device.setRoomLocation(entity.getRoomLocation());
        return device;
    }
}
