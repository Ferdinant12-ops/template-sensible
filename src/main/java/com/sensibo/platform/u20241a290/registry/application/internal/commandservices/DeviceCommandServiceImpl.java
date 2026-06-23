package com.sensibo.platform.u20241a290.registry.application.internal.commandservices;

import com.sensibo.platform.u20241a290.registry.application.commandservices.DeviceCommandService;
import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.commands.CreateDeviceCommand;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.MacAddress;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import com.sensibo.platform.u20241a290.registry.domain.repositories.DeviceRepository;
import com.sensibo.platform.u20241a290.shared.application.result.ApplicationError;
import com.sensibo.platform.u20241a290.shared.application.result.Result;
import org.springframework.stereotype.Service;

/**
 * Default implementation of the device command service. Applies the device business rules and
 * coordinates persistence through the domain repository.
 *
 * @author Incognito
 */
@Service
public class DeviceCommandServiceImpl implements DeviceCommandService {

    private final DeviceRepository deviceRepository;

    /**
     * Creates the service with its required dependencies.
     *
     * @param deviceRepository the device repository
     */
    public DeviceCommandServiceImpl(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    @Override
    public Result<Long, ApplicationError> handle(CreateDeviceCommand command) {
        if (this.deviceRepository.existsBySerialNumberAndMacAddress(
                new SerialNumber(command.serialNumber()), new MacAddress(command.macAddress()))) {
            return Result.failure(
                    ApplicationError.conflict("Device",
                            "A device with the same serial number and MAC address is already registered")
            );
        }
        var device = new Device(command);
        try {
            device = deviceRepository.save(device);
        } catch (Exception e) {
            return Result.failure(ApplicationError.unexpected("create-device", e.getMessage()));
        }
        return Result.success(device.getId());
    }
}
