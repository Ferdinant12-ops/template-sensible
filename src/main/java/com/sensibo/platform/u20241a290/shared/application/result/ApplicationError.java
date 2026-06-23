package com.sensibo.platform.u20241a290.shared.application.result;

import org.jspecify.annotations.NullMarked;

/**
 * Represents an error that occurred in the application layer.
 * Designed to be easily mapped to HTTP responses and provide structured error information.
 *
 * @param code    a machine-readable error code (e.g., "DEVICE_CONFLICT", "VALIDATION_ERROR")
 * @param message a human-readable error message
 * @param details optional additional context about the error
 * @author Incognito
 */
@NullMarked
public record ApplicationError(
        String code,
        String message,
        String details) {

    /**
     * Creates an ApplicationError with code and message only.
     *
     * @param code    the machine-readable error code
     * @param message the human-readable error message
     */
    public ApplicationError(String code, String message) {
        this(code, message, null);
    }

    /**
     * Validation error: input data is invalid or violates constraints.
     *
     * @param fieldOrConcept the field or concept that failed validation
     * @param reason         the reason the validation failed
     * @return a validation ApplicationError
     */
    public static ApplicationError validationError(String fieldOrConcept, String reason) {
        return new ApplicationError(
                "VALIDATION_ERROR",
                "Validation failed: %s".formatted(fieldOrConcept),
                reason);
    }

    /**
     * Not found error: the requested resource does not exist.
     *
     * @param resourceType the type of resource that was not found
     * @param identifier   the identifier used to look up the resource
     * @return a not found ApplicationError
     */
    public static ApplicationError notFound(String resourceType, String identifier) {
        return new ApplicationError(
                "%s_NOT_FOUND".formatted(resourceType.toUpperCase()),
                "%s not found: %s".formatted(resourceType, identifier),
                null);
    }

    /**
     * Business rule violation error: operation violates domain constraints.
     *
     * @param rule   the violated business rule
     * @param reason the reason the rule was violated
     * @return a business rule violation ApplicationError
     */
    public static ApplicationError businessRuleViolation(String rule, String reason) {
        return new ApplicationError(
                "BUSINESS_RULE_VIOLATION",
                "Business rule violation: %s".formatted(rule),
                reason);
    }

    /**
     * Conflict error: operation cannot be completed due to conflicting state.
     *
     * @param resource the resource in conflict
     * @param reason   the reason for the conflict
     * @return a conflict ApplicationError
     */
    public static ApplicationError conflict(String resource, String reason) {
        return new ApplicationError(
                "%s_CONFLICT".formatted(resource.toUpperCase()),
                "Conflict with %s".formatted(resource),
                reason);
    }

    /**
     * Unexpected error: something went wrong that should not have.
     *
     * @param context the context where the error occurred
     * @param reason  the reason for the error
     * @return an unexpected ApplicationError
     */
    public static ApplicationError unexpected(String context, String reason) {
        return new ApplicationError(
                "UNEXPECTED_ERROR",
                "Unexpected error in %s".formatted(context),
                reason);
    }
}
