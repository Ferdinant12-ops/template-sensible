package com.sensibo.platform.u20241a290.registry.application.queryservices;

import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.queries.GetDeviceById;

import java.util.Optional;

/**
 * Application service that handles device-related queries following the CQRS pattern.
 *
 * @author Incognito
 */
public interface DeviceQueryService {

    /**
     * Handles the retrieval of a device by its identifier.
     *
     * @param query the query carrying the device identifier
     * @return the device if present
     */
    Optional<Device> handle(GetDeviceById query);
}
