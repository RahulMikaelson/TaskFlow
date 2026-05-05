package com.taskflow.api.services.task;


import com.taskflow.api.dtos.task.TaskRequest;
import com.taskflow.api.dtos.task.TaskResponse;
import com.taskflow.api.dtos.task.UpdateTaskDetailsRequest;
import com.taskflow.api.dtos.task.UpdateTaskStatusRequest;

import java.util.List;
import java.util.UUID;

public interface TaskService {
    List<TaskResponse> getAllTasks();

    TaskResponse createTask(UUID projectId,TaskRequest taskRequest);

    TaskResponse getTaskById(UUID taskId);

    void deleteTask(UUID taskId);

    TaskResponse updateTaskDetails(UUID taskId, UpdateTaskDetailsRequest taskDetailsRequest);

    TaskResponse updateTaskStatus(UUID taskId, UpdateTaskStatusRequest taskStatusRequest);
}
