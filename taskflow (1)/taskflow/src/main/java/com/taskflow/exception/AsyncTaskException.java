package com.taskflow.exception;

/**
 * Custom runtime exception used to indicate failures during asynchronous task processing.
 * <p>
 * This exception is thrown by {@link com.taskflow.concurrency.TaskAsyncService}
 * when a task meets certain failure conditions (for example, tasks with even IDs).
 * <p>
 * Extends {@link RuntimeException}, so it is unchecked and does not require explicit
 * handling in method signatures.
 */
public class AsyncTaskException extends RuntimeException {

    /**
     * Constructs a new AsyncTaskException with the specified detail message.
     *
     * @param message the detail message that explains the reason for the exception
     */
    public AsyncTaskException(String message) {
        super(message);
    }
}
