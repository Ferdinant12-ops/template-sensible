package com.sensibo.platform.u20241a290.registry.domain.repositories;

import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.MacAddress;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;

import java.util.Optional;

/**
 * Domain repository abstraction for the Device aggregate. Defined in the domain layer so the
 * application services depend on the domain contract rather than on the persistence technology.
 *
 * @author Incognito
 */
public interface DeviceRepository {

    /**
     * Persists the given device and returns the stored aggregate including its generated id.
     *
     * @param device the device to persist
     * @return the persisted device
     */
    Device save(Device device);

    /**
     * Finds a device by its identifier.
     *
     * @param deviceId the device identifier
     * @return the device if present
     */
    Optional<Device> findById(Long deviceId);

    /**
     * Checks whether a device already exists with the given serial number and MAC address.
     *
     * @param serialNumber the serial number to check
     * @param macAddress   the MAC address to check
     * @return true if such a device already exists
     */
    boolean existsBySerialNumberAndMacAddress(SerialNumber serialNumber, MacAddress macAddress);
}
