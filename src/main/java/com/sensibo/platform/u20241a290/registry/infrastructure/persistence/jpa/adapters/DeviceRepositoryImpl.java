package com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.adapters;

import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.MacAddress;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import com.sensibo.platform.u20241a290.registry.domain.repositories.DeviceRepository;
import com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.assemblers.DevicePersistenceAssembler;
import com.sensibo.platform.u20241a290.registry.infrastructure.persistence.jpa.repositories.DevicePersistenceRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Infrastructure adapter that implements the domain DeviceRepository contract on top of Spring
 * Data JPA, translating between the domain aggregate and the persistence entity.
 *
 * @author Incognito
 */
@Repository
public class DeviceRepositoryImpl implements DeviceRepository {

    private final DevicePersistenceRepository devicePersistenceRepository;

    /**
     * Creates the adapter with its required dependencies.
     *
     * @param devicePersistenceRepository the Spring Data JPA repository
     */
    public DeviceRepositoryImpl(DevicePersistenceRepository devicePersistenceRepository) {
        this.devicePersistenceRepository = devicePersistenceRepository;
    }

    @Override
    public Device save(Device device) {
        var persistenceSaved = this.devicePersistenceRepository
                .save(DevicePersistenceAssembler.toPersistenceFromDomain(device));
        return DevicePersistenceAssembler.toDomainFromPersistence(persistenceSaved);
    }

    @Override
    public Optional<Device> findById(Long deviceId) {
        return this.devicePersistenceRepository.findById(deviceId)
                .map(DevicePersistenceAssembler::toDomainFromPersistence);
    }

    @Override
    public boolean existsBySerialNumberAndMacAddress(SerialNumber serialNumber, MacAddress macAddress) {
        return this.devicePersistenceRepository.existsBySerialNumberAndMacAddress(serialNumber, macAddress);
    }
}
