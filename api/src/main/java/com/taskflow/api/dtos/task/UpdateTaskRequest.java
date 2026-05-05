package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Payload to update the task's details")
public record UpdateTaskRequest(
        @Schema(
                description = "Task name",
                example = "Updated Task Name"
        )
        String taskName,
        @Schema(
                description = "Task Description",
                example = "Updated Task Description"
        )
        String taskDescription,
        @Schema(
                description = "Update the task status",
                examples = {
                        "TODO",
                        "IN_PROGRESS",
                        "DONE",
                        "CANCELLED",
                        "BLOCKED"
                }
        )
        TaskStatus taskStatus,
        @Schema(
                description = "The ID of the user being assigned to the task",
                example = "0c43a147-685b-4c13-a385-b57d91aff042"
        )
        UUID userId
) {
}
