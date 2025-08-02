package com.example.jsonview.exception;

import java.time.LocalDateTime;

/**
 * @author Anatoliy Shikin
 */
public record Error(LocalDateTime timestamp,
                    int status,
                    String error,
                    String message,
                    String path
) {
}
