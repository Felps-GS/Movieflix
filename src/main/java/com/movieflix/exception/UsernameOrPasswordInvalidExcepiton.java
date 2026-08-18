package com.movieflix.exception;

public class UsernameOrPasswordInvalidExcepiton extends RuntimeException{

    public UsernameOrPasswordInvalidExcepiton(String message){
        super(message);
    }

}
