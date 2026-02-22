package com.taskflow.service.impl;

import com.taskflow.concurrency.TaskAsyncService;
import com.taskflow.dto.PageResponse;
import com.taskflow.dto.TaskRequest;
import com.taskflow.dto.TaskResponse;
import com.taskflow.exception.ResourceNotFoundException;
import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import com.taskflow.model.User;
import com.taskflow.repository.TaskRepository;
import com.taskflow.repository.UserRepository;
import com.taskflow.service.TaskService;
import com.taskflow.status.TaskStatusHandlerFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service implementation for managing tasks. *
 *  Handles creation and retrieval of user tasks, delegates status handling,
 *  persists tasks, and triggers asynchronous processing.
 */
@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;
    private final TaskStatusHandlerFactory handlerFactory;
    private final TaskAsyncService taskAsyncService;
    /**
     * Creates a new task for a user.
     * <p>
     * Validates user existence, builds and saves a task, applies status handling,
     * triggers async processing, and returns a response DTO.
     *
     * @param request  task details (title, description, status)
     * @param username owner of the task
     * @return response DTO with saved task details
     * @throws ResourceNotFoundException if user does not exist
     */
    @Override
    public TaskResponse createTask(TaskRequest request, String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(TaskStatus.valueOf(request.getStatus()))
                .user(user)
                .build();

        handlerFactory.getHandler(task.getStatus().name()).handle(task);

        Task savedTask = taskRepository.save(task);

        taskAsyncService.processTask(savedTask);

        return mapToResponse(savedTask);
    }
    /**
     * Retrieves paginated tasks for a user.
     * <p>
     * Validates user, applies sorting and pagination, fetches tasks,
     * maps them to DTOs, and wraps results in a page response.
     *
     * @param username  user whose tasks are fetched
     * @param page      page number
     * @param size      page size
     * @param sortBy    field to sort by
     * @param direction sort direction ("asc" or "desc")
     * @return paginated response of task DTOs
     * @throws ResourceNotFoundException if user does not exist
     */
    @Override
    public PageResponse<TaskResponse> getMyTasks(
            String username,
            int page,
            int size,
            String sortBy,
            String direction) {

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Task> taskPage = taskRepository.findByUser(user, pageable);

        List<TaskResponse> tasks = taskPage.getContent()
                .stream()
                .map(this::mapToResponse)
                .toList();

        return PageResponse.<TaskResponse>builder()
                .content(tasks)
                .pageNumber(taskPage.getNumber())
                .pageSize(taskPage.getSize())
                .totalElements(taskPage.getTotalElements())
                .totalPages(taskPage.getTotalPages())
                .last(taskPage.isLast())
                .build();
    }

    /** Converts a Task entity into a TaskResponse DTO.
     * @param task entity to convert
     * @return response DTO
     * */

    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .build();
    }
}

