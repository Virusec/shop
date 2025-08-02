package com.example.jsonview.exception;

/**
 * @author Anatoliy Shikin
 */
public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException(String email) {
        super("Email already in use: " + email);
    }
}
