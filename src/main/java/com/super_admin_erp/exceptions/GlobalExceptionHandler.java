package com.super_admin_erp.exceptions;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<Map<String, String>> handleDataIntegrityViolation(
            org.springframework.dao.DataIntegrityViolationException ex) {

//        String message = "Cannot delete , because this is referenced in another record.";
        String message = "Action not allowed: record in use.";

        // You can also parse ex.getMostSpecificCause().getMessage() to extract details
        String dbMessage = ex.getMostSpecificCause().getMessage();

        return ResponseEntity
                .status(HttpStatus.CONFLICT)  // 409 Conflict
                .body(Map.of(
                        "error", message,
                        "details", dbMessage
                ));
    }
}