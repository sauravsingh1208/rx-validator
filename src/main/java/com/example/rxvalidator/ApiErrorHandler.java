package com.example.rxvalidator;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.*;

@RestControllerAdvice
public class ApiErrorHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity handleValidation(MethodArgumentNotValidException ex) {
        List errors = new ArrayList();
        for (FieldError err : ex.getBindingResult().getFieldErrors()) {
            errors.add(Map.of(
                    "field", err.getField(),
                    "rejectedValue", String.valueOf(err.getRejectedValue()),
                    "reason", Objects.requireNonNullElse(err.getDefaultMessage(), "Invalid value")
            ));
        }
        return ResponseEntity.badRequest().body(Map.of(
                "valid", false,
                "errors", errors
        ));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity handleBadJson(HttpMessageNotReadableException ex) {
        return ResponseEntity.badRequest().body(Map.of(
                "valid", false,
                "errors", List.of(Map.of(
                        "field", "payload",
                        "rejectedValue", "unparseable",
                        "reason", "Malformed JSON or non-numeric text entered in a numeric field."
                ))
        ));
    }
}