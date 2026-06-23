package com.sensibo.platform.u20241a290.registry.interfaces.rest;

import com.sensibo.platform.u20241a290.registry.application.commandservices.DeviceCommandService;
import com.sensibo.platform.u20241a290.registry.application.queryservices.DeviceQueryService;
import com.sensibo.platform.u20241a290.registry.domain.model.aggregates.Device;
import com.sensibo.platform.u20241a290.registry.domain.model.queries.GetDeviceById;
import com.sensibo.platform.u20241a290.registry.interfaces.rest.resources.CreateDeviceResource;
import com.sensibo.platform.u20241a290.registry.interfaces.rest.transform.CreateDeviceCommandFromResourceAssembler;
import com.sensibo.platform.u20241a290.registry.interfaces.rest.transform.DeviceResourceFromEntityAssembler;
import com.sensibo.platform.u20241a290.shared.application.result.ApplicationError;
import com.sensibo.platform.u20241a290.shared.application.result.Result;
import com.sensibo.platform.u20241a290.shared.interfaces.rest.transform.ResponseEntityAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST controller that exposes the devices endpoint, supporting the registration of new devices.
 *
 * @author Incognito
 */
@RestController
@RequestMapping(value = "/api/v1/devices")
@Tag(name = "Devices", description = "Device registration endpoints")
public class DevicesController {

    private final DeviceCommandService deviceCommandService;
    private final DeviceQueryService deviceQueryService;

    /**
     * Creates the controller with its required application services.
     *
     * @param deviceCommandService the device command service
     * @param deviceQueryService   the device query service
     */
    public DevicesController(DeviceCommandService deviceCommandService, DeviceQueryService deviceQueryService) {
        this.deviceCommandService = deviceCommandService;
        this.deviceQueryService = deviceQueryService;
    }

    /**
     * Registers a new device and returns the created resource together with its generated id.
     *
     * @param resource the device data to register
     * @return the created device resource on success, or an error response otherwise
     */
    @PostMapping
    @Operation(summary = "Register a new device",
            description = "Registers a new Sensibo device and returns the created resource with its generated id")
    public ResponseEntity<?> createDevice(@RequestBody CreateDeviceResource resource) {
        var command = CreateDeviceCommandFromResourceAssembler.toCommandFromResource(resource);
        var result = this.deviceCommandService.handle(command)
                .flatMap(deviceId -> this.deviceQueryService.handle(new GetDeviceById(deviceId))
                        .<Result<Device, ApplicationError>>map(Result::success)
                        .orElseGet(() -> Result.failure(ApplicationError.notFound("Device", deviceId.toString()))));

        return ResponseEntityAssembler.toResponseEntityFromResult(
                result, DeviceResourceFromEntityAssembler::toResourceFromEntity, HttpStatus.CREATED
        );
    }
}
