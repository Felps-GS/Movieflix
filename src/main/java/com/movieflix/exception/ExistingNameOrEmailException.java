package com.movieflix.exception;

public class ExistingNameOrEmailException extends RuntimeException{

    public ExistingNameOrEmailException(String message){
        super(message);
    }

}
