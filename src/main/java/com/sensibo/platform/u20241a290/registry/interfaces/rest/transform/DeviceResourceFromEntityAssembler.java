package com.sensibo.platform.u20241a290.registry.interfaces.rest.transform;

import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.interfaces.rest.resources.DeviceResource;

/**
 * Assembler that builds a DeviceResource response from a Device aggregate, flattening its value
 * objects into plain strings.
 *
 * @author Incognito
 */
public final class DeviceResourceFromEntityAssembler {

    private DeviceResourceFromEntityAssembler() {
    }

    /**
     * Builds a device response resource from the given device aggregate.
     *
     * @param entity the device aggregate
     * @return the device response resource
     */
    public static DeviceResource toResourceFromEntity(Device entity) {
        return new DeviceResource(
                entity.getId(),
                entity.getSerialNumber().value(),
                entity.getDeviceType().name(),
                entity.getModelName(),
                entity.getMacAddress().value(),
                entity.getFirmwareVersion().value(),
                entity.getInstallationDate(),
                entity.getRoomLocation()
        );
    }
}
