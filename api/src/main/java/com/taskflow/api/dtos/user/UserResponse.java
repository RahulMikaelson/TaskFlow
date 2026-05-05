package com.taskflow.api.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(description = "User response object")
public record UserResponse(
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
                description = "User's middle name",
                example = "Micheal"
        )
        String middleName,
        @Schema(
                description = "User's last Name",
                example = "Doe"
        )
        String lastName,
        @Schema(
                description = "User's email address",
                example = "johndoe@gmail.com"
        )
        String email,
        @Schema(
                description = "User creation timestamp (UTC)",
                example = "2026-05-04T10:15:30Z"
        )
        Instant createdAt,
        @Schema(
                description = "User last updated timestamp (UTC)",
                example = "2026-05-04T10:15:30Z"
        )
        Instant updatedAt
) {
}
