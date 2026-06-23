package com.sensibo.platform.u20241a290.registry.interfaces.rest.transform;

import com.sensibo.platform.u20241a290.registry.domain.model.commands.CreateDeviceCommand;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import com.sensibo.platform.u20241a290.registry.interfaces.rest.resources.CreateDeviceResource;

/**
 * Assembler that builds a CreateDeviceCommand from a CreateDeviceResource, generating the serial
 * number value that is not supplied by the client.
 *
 * @author Incognito
 */
public final class CreateDeviceCommandFromResourceAssembler {

    private CreateDeviceCommandFromResourceAssembler() {
    }

    /**
     * Builds a create device command from the given request resource.
     *
     * @param resource the request resource
     * @return the create device command
     */
    public static CreateDeviceCommand toCommandFromResource(CreateDeviceResource resource) {
        return new CreateDeviceCommand(
                resource.userId(),
                resource.deviceType(),
                resource.modelName(),
                new SerialNumber().value(),
                resource.macAddress(),
                resource.firmwareVersion(),
                resource.installationDate(),
                resource.roomLocation()
        );
    }
}
