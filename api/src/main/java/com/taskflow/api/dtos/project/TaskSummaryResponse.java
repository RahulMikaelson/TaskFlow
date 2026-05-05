package com.taskflow.api.dtos.project;

import java.util.UUID;

public record TaskSummaryResponse(
        UUID taskId,
        String taskName,
        String taskDescription
) {
}
