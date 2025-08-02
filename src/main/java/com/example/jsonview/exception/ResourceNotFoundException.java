package com.example.jsonview.exception;

/**
 * @author Anatoliy Shikin
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
