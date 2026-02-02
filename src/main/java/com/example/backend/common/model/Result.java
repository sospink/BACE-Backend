package com.example.backend.common.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Result<T> {
    private int code;
    private String message;
    private T data;
    private String traceId;

    public static <T> Result<T> success(T data) {
        return new Result<T>(ErrorCode.SUCCESS.getCode(), ErrorCode.SUCCESS.getMessage(), data, null);
    }

    public static <T> Result<T> fail(ErrorCode errorCode, String message) {
        String msg = message == null ? errorCode.getMessage() : message;
        return new Result<T>(errorCode.getCode(), msg, null, null);
    }
}
