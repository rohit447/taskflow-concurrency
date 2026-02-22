package com.taskflow.controller;

import com.taskflow.dto.PageResponse;
import com.taskflow.dto.TaskRequest;
import com.taskflow.dto.TaskResponse;
import com.taskflow.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * SRP: HTTP handling only
 */
@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public TaskResponse createTask(
            @Valid @RequestBody TaskRequest request,
            Authentication authentication) {
        //authentication.getName() = JWT
        String username = authentication.getName();
        return taskService.createTask(request, username);
    }

/*    @GetMapping
    public List<TaskResponse> getMyTasks(Authentication authentication) {

        String username = authentication.getName();
        return taskService.getMyTasks(username);
    }*/

    @GetMapping
    public PageResponse<TaskResponse> getMyTasks
            (
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String direction,
            Authentication authentication) {

        String username = authentication.getName();

        return taskService.getMyTasks(
                username,
                page,
                size,
                sortBy,
                direction
        );
    }

    @GetMapping("/test")
    public List<String> test() {
        return List.of("A", "B", "C");
    }

}
