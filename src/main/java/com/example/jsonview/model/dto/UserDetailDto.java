package com.example.jsonview.model.dto;

import com.fasterxml.jackson.annotation.JsonView;

import java.util.List;

/**
 * @author Anatoliy Shikin
 */
public record UserDetailDto(
        @JsonView(Views.UserSummary.class)
        Long id,
        @JsonView(Views.UserSummary.class)
        String firstName,
        @JsonView(Views.UserSummary.class)
        String lastName,
        @JsonView(Views.UserSummary.class)
        String email,
        @JsonView(Views.UserDetails.class)
        List<OrderDto> orders
) {
}
