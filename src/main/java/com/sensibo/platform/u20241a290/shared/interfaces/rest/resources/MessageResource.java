package com.sensibo.platform.u20241a290.shared.interfaces.rest.resources;

/**
 * Resource used for simple success or informational REST responses.
 *
 * @param message the message to return to the client
 * @author Incognito
 */
public record MessageResource(String message) {
}
