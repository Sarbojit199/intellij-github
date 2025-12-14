package com.emailsender.Java_email.exception;

public class AccountDeactivatedException extends RuntimeException{

    public AccountDeactivatedException(String message) {
        super(message);
    }
}
