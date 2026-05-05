package com.taskflow.api.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

public record UserSummaryResponse(
        @Schema(
                description = "Unique User Identifier",
                example = "20602a0c-a024-4a9d-9d52-6f8ea0e0a917"
        )
        UUID userId,
        @Schema(
                description = "User's first name",
                example = "John"
        )
        String firstName,
        @Schema(
                description = "User's last Name",
                example = "Doe"
        )
        String lastName,
        @Schema(
                description = "User's email address",
                example = "johndoe@gmail.com"
        )
        String email
) {
}
