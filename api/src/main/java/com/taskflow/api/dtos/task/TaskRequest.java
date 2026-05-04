package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;

public record TaskRequest(
        String taskName,
        String taskDescription,
        TaskStatus taskStatus
) {
}
