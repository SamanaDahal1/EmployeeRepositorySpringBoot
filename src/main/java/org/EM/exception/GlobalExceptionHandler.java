package org.EM.exception;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.EM.dto.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ErrorResponse handleValidationError (MethodArgumentNotValidException exception){
        Map<String ,String> errors = new HashMap<>();
        List<FieldError> listError = exception.getBindingResult().getFieldErrors();
        for(FieldError error:listError){
            errors.put(error.getField(),error.getDefaultMessage());
        }
        return new ErrorResponse(LocalDateTime.now(), HttpStatus.BAD_REQUEST.value(),"Validation failed" ,errors);
    }
    @ExceptionHandler(ResourceNotFoundException.class)
    public ErrorResponse handleResourceNotFound (ResourceNotFoundException resourceNotFoundException){
      return new ErrorResponse(
              LocalDateTime.now(),HttpStatus.NOT_FOUND.value(), resourceNotFoundException.getMessage(),null
      );

    }
}
