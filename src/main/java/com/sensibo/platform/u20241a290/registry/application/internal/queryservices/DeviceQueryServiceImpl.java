package com.sensibo.platform.u20241a290.registry.application.internal.queryservices;

import com.sensibo.platform.u20241a290.registry.application.queryservices.DeviceQueryService;
import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.queries.GetDeviceById;
import com.sensibo.platform.u20241a290.registry.domain.repositories.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Default implementation of the device query service, delegating retrieval to the domain repository.
 *
 * @author Incognito
 */
@Service
public class DeviceQueryServiceImpl implements DeviceQueryService {

    private final DeviceRepository deviceRepository;

    /**
     * Creates the service with its required dependencies.
     *
     * @param deviceRepository the device repository
     */
    public DeviceQueryServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public Optional<Device> handle(GetDeviceById query) {
        return this.deviceRepository.findById(query.deviceId());
    }
}
