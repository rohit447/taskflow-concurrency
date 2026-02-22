package com.taskflow.exception;

/**
 * Exception thrown when a request is not authorized.
 * <p>
 * This is a custom unchecked exception that extends {@link RuntimeException}.
 * It is typically used in service or controller layers to indicate that
 * the client does not have the necessary permissions or authentication
 * to access a resource or perform an action.
 * <p>
 * exception and returns an appropriate HTTP 401 UNAUTHORIZED response.
 */
public class UnauthorizedException extends RuntimeException {

    /**
     * Constructs a new UnauthorizedException with the specified detail message.
     *
     * @param message the detail message explaining why the request is unauthorized
     */
    public UnauthorizedException(String message) {
        super(message);
    }
}
