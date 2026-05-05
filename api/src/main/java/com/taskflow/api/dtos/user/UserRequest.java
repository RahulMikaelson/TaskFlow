package com.taskflow.api.dtos.user;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "User request payload")
public record UserRequest(
        @Schema(
                description = "First name of user",
                example = "John"
        )
        String firstName,
        @Schema(
                description = "Middle name of user",
                example = "Micheal"
        )
        String middleName,
        @Schema(
                description = "Last name of user",
                example = "Doe"
        )
        String lastName,
        @Schema(
                description = "Email address of user",
                example = "johndoe@gmail.com"
        )
        String email
) {
}
