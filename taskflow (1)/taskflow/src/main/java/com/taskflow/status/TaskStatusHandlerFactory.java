package com.taskflow.status;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class TaskStatusHandlerFactory {

    private final Map<String, TaskStatusHandler> handlers;

    public TaskStatusHandlerFactory(List<TaskStatusHandler> handlerList) {
        this.handlers = handlerList.stream()
                .collect(Collectors.toMap(
                        TaskStatusHandler::supports,
                        Function.identity()
                ));
    }

    public TaskStatusHandler getHandler(String status) {
        return handlers.get(status);
    }
}
