package com.recruit_ease.hiring_managment.modules.exceptions;

public class UserFoundException extends RuntimeException {
    public UserFoundException() {
        super("User already exists");
    }

}
