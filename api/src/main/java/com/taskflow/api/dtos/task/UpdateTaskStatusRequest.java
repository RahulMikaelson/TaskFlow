package com.taskflow.api.dtos.task;

import com.taskflow.api.enums.TaskStatus;
import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Payload to update task's status")
public record UpdateTaskStatusRequest(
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
        TaskStatus taskStatus
) {
}
