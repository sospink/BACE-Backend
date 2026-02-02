package com.example.backend.common.exception;

import com.example.backend.common.model.ErrorCode;
import lombok.Getter;

@Getter
public class BizException extends RuntimeException {
    private final int code;

    public BizException(ErrorCode errorCode, String message) {
        super(message == null ? errorCode.getMessage() : message);
        this.code = errorCode.getCode();
    }

    public BizException(int code, String message) {
        super(message);
        this.code = code;
    }
}
