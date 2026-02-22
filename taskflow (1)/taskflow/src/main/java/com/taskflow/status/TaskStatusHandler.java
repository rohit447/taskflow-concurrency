package com.taskflow.status;


import com.taskflow.model.Task;

public interface TaskStatusHandler {

    void handle(Task task);

    String supports();
}
