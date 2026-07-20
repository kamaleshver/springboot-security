package com.jvls.spring_security_demo.exception;

import com.jvls.spring_security_demo.ErrorResponse.errorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ResourceNotFoundExecption{

    @ExceptionHandler({
            RuntimeException.class
    })
    public ResponseEntity<errorResponse> handleNotFound(
            RuntimeException ex,
            HttpServletRequest request) {

        errorResponse error = new errorResponse(
                LocalDateTime.now(),
                HttpStatus.NOT_FOUND.value(),
                HttpStatus.NOT_FOUND.getReasonPhrase(),
                ex.getMessage(),
                request.getRequestURI()
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
}
