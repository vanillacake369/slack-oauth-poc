package com.poc.slack.global.exception;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException {

    private Exception originException;
    private final ErrorCode errorCode;
    private final String message;
    private final String additionalInfo;
    private Object additionalDto;

    public CustomException(ErrorCode errorCode) {
        this.errorCode = errorCode;
        this.message = errorCode.getMessage();
        this.additionalInfo = null;
        this.additionalDto = null;
    }

    public CustomException(ErrorCode errorCode, String additionalMessage) {
        this.errorCode = errorCode;
        this.message = errorCode.getMessage();
        this.additionalInfo = additionalMessage;
        this.additionalDto = null;
    }

    public CustomException(ErrorCode errorCode, Exception exception) {
        this.errorCode = errorCode;
        this.originException = exception;
        this.message = errorCode.getMessage();
        this.additionalInfo = null;
        this.additionalDto = null;
    }

    public CustomException(ErrorCode errorCode, Object additionalInfoDto) {
        this.errorCode = errorCode;
        this.additionalDto = additionalInfoDto;
        this.message = errorCode.getMessage();
        this.additionalInfo = null;
    }
}
