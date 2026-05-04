package com.taskflow.api.dtos.project;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Payload to update the project's details")
public record UpdateProjectDetailsRequest(
        @Schema(
                description = "Project name",
                example = "Updated Project Name"
        )
        String projectName,
        @Schema(
                description = "Project description",
                example = "Updated Project Description"
        )
        String projectDescription
){}
