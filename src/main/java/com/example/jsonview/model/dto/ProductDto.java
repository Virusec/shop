package com.example.jsonview.model.dto;

import java.math.BigDecimal;

/**
 * @author Anatoliy Shikin
 */
public record ProductDto(
        Long id,
        String name,
        String description,
        BigDecimal price
) {
}
