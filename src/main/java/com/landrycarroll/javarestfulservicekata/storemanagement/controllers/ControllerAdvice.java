package com.landrycarroll.javarestfulservicekata.storemanagement.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class ControllerAdvice {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ProblemDetail> handleIllegalArgument(
            IllegalArgumentException ex,
            HttpServletRequest request
    ) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        problem.setTitle("Validation Error");

        // Attach hypermedia links
        problem.setProperty("_links", Map.of(
                "self", Map.of("href", request.getRequestURI()),
                "users", Map.of("href", "/api/users"),
                "retry", Map.of("href", request.getRequestURI(), "method", "POST")
        ));

        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler(org.springframework.dao.DataIntegrityViolationException.class)
    public ResponseEntity<ProblemDetail> handleDataIntegrityViolation(
            org.springframework.dao.DataIntegrityViolationException ex,
            HttpServletRequest request
    ) {
        String message = "A database constraint was violated.";
        HttpStatus status = HttpStatus.CONFLICT;

        // Try to guess the friendly error based on constraint text (optional improvement)
        if (ex.getMessage() != null && ex.getMessage().toLowerCase().contains("email")) {
            message = "A user with that email already exists.";
        }

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, message);
        problem.setTitle("Constraint Violation");
        problem.setProperty("errorType", "DATA_INTEGRITY");
        problem.setProperty("originalMessage", ex.getMostSpecificCause().getMessage());
        problem.setProperty("path", request.getRequestURI());

        // Add helpful HATEOAS links for the client
        problem.setProperty("_links", Map.of(
                "self", Map.of("href", request.getRequestURI()),
                "users", Map.of("href", "/api/users"),
                "search-by-email", Map.of("href", "/api/users/search?email={email}", "templated", true),
                "retry", Map.of("href", request.getRequestURI(), "method", "POST")
        ));

        return ResponseEntity.status(status).body(problem);
    }
}
