package com.movieflix.config;

import com.movieflix.exception.ExistingNameOrEmailException;
import com.movieflix.exception.PasswordWeakException;
import com.movieflix.exception.UsernameOrPasswordInvalidExcepiton;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ApplicationControllerAdvace {

    @ExceptionHandler(UsernameOrPasswordInvalidExcepiton.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String handleNotFoundException(UsernameOrPasswordInvalidExcepiton ex) {
        return ex.getMessage();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String ,String> handleArgumentNotValidException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            errors.put(((FieldError) error).getField(), error.getDefaultMessage());
        });
        return errors;
    }

    @ExceptionHandler(ExistingNameOrEmailException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String hadleExistingNameOrEmailException(ExistingNameOrEmailException ex){
        return ex.getMessage();
    }

    @ExceptionHandler(PasswordWeakException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public String hadlePasswordWeakException(PasswordWeakException ex){
        return ex.getMessage();
    }





}
