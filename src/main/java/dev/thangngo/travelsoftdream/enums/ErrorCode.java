package dev.thangngo.travelsoftdream.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {

    APP_EXCEPTION(1000, "App exception", HttpStatus.INTERNAL_SERVER_ERROR),
    VALID_FAILED(1001, "Validation failed", HttpStatus.BAD_REQUEST),
    USER_IS_EXISTED(1002, "User is existed", HttpStatus.BAD_REQUEST),
    USER_NOT_FOUND(1003, "User not found", HttpStatus.NOT_FOUND);

    private final int code;
    private final String message;
    private final HttpStatus status;



}
