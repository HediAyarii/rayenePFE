package com.dev.crm.exception;

import lombok.Getter;
import lombok.Setter;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.List;

@Getter
@Setter
@ResponseStatus(HttpStatus.CONFLICT)
public class UserAlreadyExistException extends RuntimeException {

    List<RestError.FieldError> errors;

    public UserAlreadyExistException(List<String> erroredFields) {
        super("User already exists");
        this.errors = erroredFields.stream()
                .map(field -> new RestError.FieldError(field, String.format("%s already exists", field)))
                .toList();
    }

}