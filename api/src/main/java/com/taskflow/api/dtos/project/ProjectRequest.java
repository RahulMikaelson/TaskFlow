package com.taskflow.api.dtos.project;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Project Request Payload")
public record ProjectRequest(
        @Schema(
                description = "Name of the project",
                example = "TaskFlow"
        )
        String projectName,
        @Schema(
                description = "Detailed description of the project",
                example = "Project management tool to track project and task in Organization"
        )
        String projectDescription
){}
