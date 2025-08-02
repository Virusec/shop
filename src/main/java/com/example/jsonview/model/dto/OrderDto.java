package com.example.jsonview.model.dto;

import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.constraints.DecimalMin;

import java.math.BigDecimal;

/**
 * @author Anatoliy Shikin
 */
public record OrderDto(
        @JsonView(Views.UserDetails.class)
        Long id,
        @JsonView(Views.UserDetails.class)
        String status,
        @JsonView(Views.UserDetails.class)
        @DecimalMin(value = "0.0", inclusive = false)
        BigDecimal totalAmount
) {
}
