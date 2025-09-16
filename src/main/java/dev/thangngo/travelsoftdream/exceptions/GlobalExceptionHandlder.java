package dev.thangngo.travelsoftdream.exceptions;

import dev.thangngo.travelsoftdream.enums.ErrorCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandlder {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandlder.class);

    @ExceptionHandler(AppException.class)
    public ResponseEntity<String> handleAppException(AppException e) {
        log.warn("AppException: {}", e.getMessage());
        ErrorCode errorCode = e.getErrorCode();
        return buildResponse(errorCode, errorCode.getMessage(), errorCode.getStatus());
    }


    private ResponseEntity<String> buildResponse(ErrorCode errorCode, String message, HttpStatus status) {
        return new ResponseEntity<>(message, status);
    }
}
