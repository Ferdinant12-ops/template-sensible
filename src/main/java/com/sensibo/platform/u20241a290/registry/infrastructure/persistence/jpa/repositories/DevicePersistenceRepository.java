package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.repositories;

import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.MacAddress;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.entities.DevicePersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the device persistence entity.
 *
 * @author Incognito
 */
@Repository
public interface DevicePersistenceRepository extends JpaRepository<DevicePersistenceEntity, Long> {

    /**
     * Checks whether a device exists with the given serial number and MAC address.
     *
     * @param serialNumber the serial number to check
     * @param macAddress   the MAC address to check
     * @return true if such a device exists
     */
    boolean existsBySerialNumberAndMacAddress(SerialNumber serialNumber, MacAddress macAddress);
}
