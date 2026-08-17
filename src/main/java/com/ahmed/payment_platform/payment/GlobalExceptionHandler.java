package com.ahmed.payment_platform.payment;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex){
       ex.getBindingResult().getFieldErrors().forEach(fieldError -> {
           System.out.println(fieldError.getField() + ": " + fieldError.getDefaultMessage());
       });
         ApiErrorResponse errorResponse = new ApiErrorResponse();
          errorResponse.setStatus(400);
          errorResponse.setMessage("Validation failed: " + ex.getBindingResult().getFieldErrors().stream()
                 .map(fieldError -> fieldError.getField() + ": " + fieldError.getDefaultMessage())
                 .reduce((s1, s2) -> s1 + ", " + s2).orElse(""));

          return ResponseEntity.badRequest().body(errorResponse);
    }

}
