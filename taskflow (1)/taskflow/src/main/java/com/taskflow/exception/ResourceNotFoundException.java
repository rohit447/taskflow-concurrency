package com.taskflow.exception;

/**
 * Exception thrown when a requested resource cannot be found.
 * <p>
 * This is a custom unchecked exception that extends {@link RuntimeException}.
 * It is typically used in service or controller layers to indicate that
 * a resource (such as an entity, record, or file) does not exist.
 * <p>
 * exception and returns an appropriate HTTP 404 NOT FOUND response.
 */
public class ResourceNotFoundException extends RuntimeException {

    /**
     * Constructs a new ResourceNotFoundException with the specified detail message.
     *
     * @param message the detail message explaining which resource was not found
     */
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
