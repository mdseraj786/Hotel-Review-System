package com.rating.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;


@RestControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(ResourcesNotFoundException.class)
    public ResponseEntity<Map<String,Object>> handlerExceptionResourceNotFoundException(ResourcesNotFoundException ex){
        String message = ex.getMessage();

        Map<String , Object> response = Map.of("message",message,
                "success",true,
                "status",HttpStatus.NOT_FOUND);


        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }
}
