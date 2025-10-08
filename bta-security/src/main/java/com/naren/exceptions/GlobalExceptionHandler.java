package com.naren.exceptions;

import com.naren.entity.ErrorObject;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    // Handle ResourceNotFoundException
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorObject> handleResourceNotFoundException(ResourceNotFoundException ex) {
        return buildErrorResponse(
                "Resource not found",
                HttpStatus.NOT_FOUND,
                Collections.singletonList(ex.getMessage())
        );
    }

    // Handle ItemExistsException
    @ExceptionHandler(ItemExistsException.class)
    public ResponseEntity<ErrorObject> handleItemExistsException(ItemExistsException ex) {
        return buildErrorResponse(
                "Conflict occurred",
                HttpStatus.CONFLICT,
                Collections.singletonList(ex.getMessage())
        );
    }

    // Handle MethodArgumentTypeMismatchException
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorObject> handleMethodArgumentMismatchException(MethodArgumentTypeMismatchException ex) {
        String message = String.format("Invalid value '%s' for parameter '%s'", ex.getValue(), ex.getName());
        return buildErrorResponse(
                "Bad request",
                HttpStatus.BAD_REQUEST,
                Collections.singletonList(message)
        );
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        List<String> errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.toList());

        return new ResponseEntity<>(buildErrorResponse(
                "Validation failed",
                HttpStatus.BAD_REQUEST,
                errors
        ), HttpStatus.BAD_REQUEST);
    }

    // Handle all other exceptions
    // Utility method to build ErrorObject response with details
    private ResponseEntity<ErrorObject> buildErrorResponse(String message, HttpStatus status, List<String> details) {
        ErrorObject errorObject = new ErrorObject();
        errorObject.setStatusCode(status.value());
        errorObject.setMessage(message);
        errorObject.setDetails(details);
        errorObject.setTimestamp(new Date());
        return new ResponseEntity<>(errorObject, status);
    }



    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorObject> handleGeneralException(Exception ex) {
        return buildErrorResponse(
                "Internal server error",
                HttpStatus.INTERNAL_SERVER_ERROR,
                Collections.singletonList(ex.getMessage())
        );
    }
}
