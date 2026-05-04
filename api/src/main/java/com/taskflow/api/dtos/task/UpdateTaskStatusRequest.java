package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;

public record UpdateTaskStatusRequest(
        TaskStatus taskStatus
) {
}
