package com.taskflow.api.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;

public record UpdateUserDetailsRequest(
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
                description = "User's last name",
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
