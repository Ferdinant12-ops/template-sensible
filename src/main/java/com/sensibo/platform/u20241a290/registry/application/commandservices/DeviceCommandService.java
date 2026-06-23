package com.sensibo.platform.u20241a290.registry.application.commandservices;

import com.sensibo.platform.u20241a290.registry.domain.model.commands.CreateDeviceCommand;
import com.sensibo.platform.u20241a290.shared.application.result.ApplicationError;
import com.sensibo.platform.u20241a290.shared.application.result.Result;

/**
 * Application service that handles device-related commands following the CQRS pattern.
 *
 * @author Incognito
 */
public interface DeviceCommandService {

    /**
     * Handles the creation of a new device.
     *
     * @param command the create device command
     * @return a result holding the generated device identifier or an application error
     */
    Result<Long, ApplicationError> handle(CreateDeviceCommand command);
}
