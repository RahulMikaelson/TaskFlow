package com.taskflow.api.dtos.task;

public record UpdateTaskDetailsRequest(
        String taskName,
        String taskDescription
) {
}
