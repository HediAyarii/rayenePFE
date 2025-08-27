package com.dev.crm.config;

import com.dev.crm.exception.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;
import java.util.LinkedList;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class ExceptionsHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<RestError> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        List<RestError.FieldError> errors = new LinkedList<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String fieldName = ((FieldError) error).getField();
            String errorMessage = error.getDefaultMessage();
            errors.add(new RestError.FieldError(fieldName, errorMessage));
        });
        RestError error = createError("Validation failed", HttpStatus.BAD_REQUEST, ex, errors);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ResponseEntity<RestError> handleBadCredentialsException(BadCredentialsException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.FORBIDDEN, ex);
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(value = BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<RestError> handleBadRequestException(BadRequestException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.BAD_REQUEST, ex);
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(value = NotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<RestError> handleNotFoundException(NotFoundException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.NOT_FOUND, ex);
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = UnauthorizedException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public ResponseEntity<RestError> handleUnauthorizedException(UnauthorizedException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.UNAUTHORIZED, ex);
        return new ResponseEntity<>(error, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(value = ForbiddenException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public ResponseEntity<RestError> handleUnauthorizedException(ForbiddenException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.FORBIDDEN, ex);
        return new ResponseEntity<>(error, HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(value = UserAlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<RestError> handleUserAlreadyExistException(UserAlreadyExistException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(ex.getMessage(), HttpStatus.CONFLICT, ex, ex.getErrors());
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(value = AlreadyExistException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ResponseEntity<RestError> handleAlreadyExistException(AlreadyExistException ex) {
        log.debug("Error {}", ex.getMessage(), ex);
        RestError error = createError(HttpStatus.CONFLICT, ex);
        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }

    private RestError createError(HttpStatus status, Exception e) {
        return RestError.builder()
                .timestamp(Instant.now().toEpochMilli())
                .status(status.value())
                .type(status.getReasonPhrase())
                .exception(e.getClass().getSimpleName())
                .errors(new LinkedList<>())
                .message(e.getMessage())
                .build();
    }

    private RestError createError(String message, HttpStatus status, Exception e) {
        return RestError.builder()
                .timestamp(Instant.now().toEpochMilli())
                .status(status.value())
                .type(status.getReasonPhrase())
                .exception(e.getClass().getSimpleName())
                .errors(new LinkedList<>())
                .message(message)
                .build();
    }

    private RestError createError(String message, HttpStatus status, Exception e, List<RestError.FieldError> errors) {
        return RestError.builder()
                .timestamp(Instant.now().toEpochMilli())
                .status(status.value())
                .type(status.getReasonPhrase())
                .exception(e.getClass().getSimpleName())
                .errors(errors)
                .message(message)
                .build();
    }

}
