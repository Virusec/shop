package com.example.jsonview.model.dto;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * @author Anatoliy Shikin
 */
public record UserDto(
        @JsonView(Views.UserSummary.class)
        @NotBlank(message = "First name must not be empty")
        @Size(min = 2, max = 50)
        String firstName,
        @JsonView(Views.UserSummary.class)
        @NotBlank(message = "Last name must not be empty") @Size(min = 2, max = 50)
        String lastName,
        @JsonView(Views.UserSummary.class)
        @NotBlank(message = "Email must not be empty") @Email
        String email
) {
}
