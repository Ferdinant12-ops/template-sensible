package com.sensibo.platform.u20241a290.registry.domain.model.valueobjects;

import java.util.Arrays;

/**
 * Enumeration of the supported Sensibo device types, each carrying a numeric identifier
 * that is used when persisting the device type to the relational database.
 *
 * @author Incognito
 */
public enum DeviceTypes {
    SMART_AC_CONTROLLER(1),
    ROOM_SENSOR(2),
    AIR_QUALITY_MONITOR(3),
    DOOR_WINDOW_SENSOR(4);

    private final int id;

    DeviceTypes(int id) {
        this.id = id;
    }

    /**
     * Returns the numeric identifier of this device type.
     *
     * @return the numeric identifier
     */
    public int getId() {
        return id;
    }

    /**
     * Resolves a device type from its numeric identifier.
     *
     * @param id the numeric identifier
     * @return the matching device type
     */
    public static DeviceTypes fromValue(int id) {
        return Arrays.stream(DeviceTypes.values())
                .filter(dt -> dt.id == id)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("[DeviceTypes] Invalid value for DeviceTypes: " + id));
    }

    /**
     * Resolves a device type from its name, ignoring case.
     *
     * @param name the device type name
     * @return the matching device type
     */
    public static DeviceTypes fromString(String name) {
        return Arrays.stream(DeviceTypes.values())
                .filter(dt -> dt.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("[DeviceTypes] Invalid string for DeviceTypes: " + name));
    }
}
