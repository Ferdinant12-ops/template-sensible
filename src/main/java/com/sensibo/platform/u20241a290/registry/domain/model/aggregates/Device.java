package com.sensibo.platform.u20241a290.registry.domain.model.aggregates;

import com.sensibo.platform.u20241a290.registry.domain.model.commands.CreateDeviceCommand;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.DeviceTypes;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.MacAddress;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SensiboUserId;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.SerialNumber;
import com.sensibo.platform.u20241a290.registry.domain.model.valueobjects.Version;
import com.sensibo.platform.u20241a290.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

/**
 * Device aggregate root of the registry bounded context. Represents a Sensibo device registered
 * in the platform together with its descriptive attributes and value objects.
 *
 * @author Incognito
 */
@Getter
@Setter
public class Device extends AbstractDomainAggregateRoot<Device> {

    private Long id;

    private SensiboUserId userId;

    private DeviceTypes deviceType;

    private String modelName;

    private SerialNumber serialNumber;

    private MacAddress macAddress;

    private Version firmwareVersion;

    private LocalDate installationDate;

    private String roomLocation;

    /**
     * Default constructor required when reconstructing the aggregate from persistence.
     */
    public Device() {
    }

    /**
     * Builds a new device from a create command, translating primitive values into value objects.
     *
     * @param command the command carrying the device data
     */
    public Device(CreateDeviceCommand command) {
        this.userId = new SensiboUserId(command.userId());
        this.deviceType = DeviceTypes.fromString(command.deviceType());
        this.modelName = command.modelName();
        this.serialNumber = new SerialNumber(command.serialNumber());
        this.macAddress = new MacAddress(command.macAddress());
        this.firmwareVersion = new Version(command.firmwareVersion());
        this.installationDate = command.installationDate();
        this.roomLocation = command.roomLocation();
    }
}
