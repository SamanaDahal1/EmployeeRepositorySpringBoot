package org.EM.exception;

import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Map<String,String> handleValidationError (MethodArgumentNotValidException exception){
        Map<String ,String> errors = new HashMap<>();
        List<FieldError> listError = exception.getBindingResult().getFieldErrors();
        for(FieldError error:listError){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return errors;
    }
}
