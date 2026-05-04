package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;

import java.time.Instant;
import java.util.UUID;

public record TaskResponse(
        UUID taskId,
        String taskName,
        String taskDescription,
        TaskStatus taskStatus,
        Instant createdAt,
        Instant updatedAt
) {
}
