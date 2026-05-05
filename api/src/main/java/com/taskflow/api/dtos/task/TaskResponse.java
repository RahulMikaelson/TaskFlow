package com.taskflow.api.dtos.task;

import com.taskflow.api.dtos.user.UserSummaryResponse;
import com.taskflow.api.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "Task response object")
public record TaskResponse(
        @Schema(
                description = "Unique task identifier",
                example = "3fa85f64-5717-4562-b3fc-2c963f66afa6"
        )
        UUID taskId,
        @Schema(
                description = "Name of the task",
                example = "Build Rest APIs"
        )
        String taskName,
        @Schema(
                description = "Detailed description of the task",
                example = "Implement CRUD APIs for the task-flow application"
        )
        String taskDescription,
        @Schema(
                description = "Current state of the task",
                example = "TODO"
        )
        TaskStatus taskStatus,
        UserSummaryResponse user,
        @Schema(
                description = "Task creation timestamp (UTC)",
                example = "2026-05-04T10:15:30Z"
        )
        Instant createdAt,
        @Schema(
                description = "Last updated timestamp (UTC)",
                example = "2026-05-04T12:00:00Z"
        )
        Instant updatedAt
) {
}
