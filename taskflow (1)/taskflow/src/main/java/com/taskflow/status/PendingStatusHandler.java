package com.taskflow.status;

import com.taskflow.model.Task;
import com.taskflow.model.TaskStatus;
import org.springframework.stereotype.Component;

@Component
public class PendingStatusHandler implements TaskStatusHandler {

    @Override
    public void handle(Task task) {
        task.setStatus(TaskStatus.valueOf("PENDING"));
    }

    @Override
    public String supports() {
        return "PENDING";
    }
}
