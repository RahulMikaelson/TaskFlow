package com.taskflow.api.dtos.error;

import java.time.Instant;

public record ErrorResponse(
        String errorCode,
        String errorMessage,
        Instant timeStamp
) {
}
