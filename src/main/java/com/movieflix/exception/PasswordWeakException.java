package com.movieflix.exception;

public class PasswordWeakException extends RuntimeException{

    public PasswordWeakException(String message){
        super(message);
    }

}
