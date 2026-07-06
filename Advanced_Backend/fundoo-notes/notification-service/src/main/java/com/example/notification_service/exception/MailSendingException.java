package com.example.notification_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.INTERNAL_SERVER_ERROR)
public class MailSendingException extends RuntimeException {
    public MailSendingException(String message) {
        super(message);
    }
    
    public MailSendingException(String message, Throwable cause) {
        super(message, cause);
    }
}
