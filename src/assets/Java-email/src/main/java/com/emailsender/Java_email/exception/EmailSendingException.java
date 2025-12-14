package com.emailsender.Java_email.exception;

public class EmailSendingException extends RuntimeException{

    public EmailSendingException(String message,Throwable cause) {
        super(message, cause);
    }
}
