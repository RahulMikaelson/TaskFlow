package com.taskflow.api.dtos.error;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(name = "Error Response")
public record ErrorResponse(
        @Schema(
                description = "Error title",
                examples = {
                        "TASK_NOT_FOUND",
                        "RESOURCE_NOT_FOUND",
                }
        )
        String title,
        @Schema(
                description = "Error status",
                examples = {
                        "400",
                        "404",
                        "500"
                }
        )
        Integer status,
        @Schema(
                name = "Error detail",
                examples = {
                        "Task not found with id: 3fa85f64-5717-4562-b3fc-2c963f66afa6",
                        "Request validation failed",
                }
        )
        String detail,
        @Schema(
                name = "Error instance",
                examples={
                        "/api/v1/tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6",
                        "/api/v1/tasks/3fa85f64-5717-4562-b3fc-2c963f66afa6/updateStatus",
                }
        )
        String instance
) {
}
