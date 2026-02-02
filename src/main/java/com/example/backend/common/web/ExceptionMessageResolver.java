package com.example.backend.common.web;

import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import javax.validation.ConstraintViolationException;
import java.util.stream.Collectors;

public final class ExceptionMessageResolver {
    private ExceptionMessageResolver() {
    }

    public static String resolve(Exception ex) {
        if (ex instanceof MethodArgumentNotValidException) {
            MethodArgumentNotValidException e = (MethodArgumentNotValidException) ex;
            return e.getBindingResult().getFieldErrors().stream()
                    .map(ExceptionMessageResolver::formatFieldError)
                    .collect(Collectors.joining("; "));
        }
        if (ex instanceof BindException) {
            BindException e = (BindException) ex;
            return e.getBindingResult().getFieldErrors().stream()
                    .map(ExceptionMessageResolver::formatFieldError)
                    .collect(Collectors.joining("; "));
        }
        if (ex instanceof ConstraintViolationException) {
            ConstraintViolationException e = (ConstraintViolationException) ex;
            return e.getConstraintViolations().stream()
                    .map(v -> v.getPropertyPath() + ":" + v.getMessage())
                    .collect(Collectors.joining("; "));
        }
        return ex.getMessage();
    }

    private static String formatFieldError(FieldError fieldError) {
        return fieldError.getField() + ":" + fieldError.getDefaultMessage();
    }
}
