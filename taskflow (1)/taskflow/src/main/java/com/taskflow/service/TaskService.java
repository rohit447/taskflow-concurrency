package com.taskflow.service;

import com.taskflow.dto.PageResponse;
import com.taskflow.dto.TaskRequest;
import com.taskflow.dto.TaskResponse;

import java.util.List;
/**
 * TaskService is responsible only for
 * business logic related to tasks.
 * Controller never talks to repository directly.
 *
 * SOLID:
 * - SRP: Only task logic
 * - DIP: Depends on interface
 */

public interface TaskService {

    TaskResponse createTask(TaskRequest request, String username);

    PageResponse<TaskResponse> getMyTasks(
            String username,
            int page,
            int size,
            String sortBy,
            String direction
    );

}
