package com.dev.crm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.UNAUTHORIZED)
public class UnauthorizedWebsocketConnectionException extends RuntimeException {
    public UnauthorizedWebsocketConnectionException() {
        super("Unauthorized Websocket Connection Request");
    }
}
