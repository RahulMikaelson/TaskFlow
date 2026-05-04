package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Task request payload")
public record TaskRequest(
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
                description = "Task status",
                examples = "TODO"

        )
        TaskStatus taskStatus
) {
}
