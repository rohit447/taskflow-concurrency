package com.taskflow.concurrency;


import com.taskflow.exception.AsyncTaskException;

import com.taskflow.model.Task;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

/**
 * Service class responsible for processing tasks asynchronously.
 * <p>
 * This class uses Spring's {@link org.springframework.scheduling.annotation.Async}
 * to run tasks in separate threads without blocking the main thread.
 * It demonstrates logging, simulated heavy work, and error handling.
 */
@Slf4j
@Service
public class TaskAsyncService {

    /**
     * Processes a given task asynchronously.
     * <p>
     * - Logs the start of processing and the thread name. <br>
     * - If the task ID is even, throws an {@link com.taskflow.exception.AsyncTaskException}
     *   to simulate a failure. <br>
     * - Otherwise, simulates heavy work by sleeping for 5 seconds. <br>
     * - Logs completion once the task finishes.
     *
     * @param task the {@link com.taskflow.model.Task} object to be processed
     * @throws AsyncTaskException if the task ID is even (simulated failure)
     */
    @Async
    public void processTask(Task task) {

        log.info("Async processing started for task: {}", task.getId());
        log.info("Thread name: {}", Thread.currentThread().getName());

        if (task.getId() % 2 == 0) {
            throw new AsyncTaskException("Async failure for task " + task.getId());
        }

        try {
            Thread.sleep(5000); // simulate heavy work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Async processing completed for task: {}", task.getId());
    }

}

