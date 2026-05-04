package com.taskflow.api.dtos.task;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Payload to update the task's details")
public record UpdateTaskDetailsRequest(
        @Schema(
                description = "Task name",
                example = "Updated Task Name"
        )
        String taskName,
        @Schema(
                description = "Task Description",
                example = "Updated Task Description"
        )
        String taskDescription
) {
}
