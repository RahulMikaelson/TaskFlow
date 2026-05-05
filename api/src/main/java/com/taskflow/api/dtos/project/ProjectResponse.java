package com.taskflow.api.dtos.project;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(description = "Project response object")
public record ProjectResponse(
        @Schema(
                description = "Unique Project Identifier",
                example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        UUID projectId,
        @Schema(
                description = "Name of the project",
                example = "TaskFlow"
        )
        String projectName,
        @Schema(
                description = "Detailed description of the project",
                example = "Project management tool to track project and task in Organization"
        )
        String projectDescription,
        @Schema(
                description = "Project creation timestamp (UTC)",
                example = "2026-05-04T10:15:30Z"
        )
        Instant createdAt,
        @Schema(
                description = "Project creation timestamp (UTC)",
                example = "2026-05-04T10:15:30Z"
        )
        Instant updatedAt,
        List<TaskSummaryResponse> tasks
) {
}
