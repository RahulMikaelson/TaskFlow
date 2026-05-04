package com.taskflow.api.dtos.error;

public record ErrorResponse(
        String title,
        Integer status,
        String detail,
        String instance
) {
}
