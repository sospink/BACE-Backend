package com.example.backend.common.web;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import cn.dev33.satoken.exception.NotRoleException;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import com.example.backend.common.model.Result;
import com.example.backend.common.trace.TraceIdUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolationException;

@RestControllerAdvice
public class GlobalExceptionHandler {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(BizException.class)
    public Result<Void> handleBizException(BizException ex) {
        log.warn("BizException", ex);
        Result<Void> result = Result.fail(ErrorCode.BIZ_ERROR, ex.getMessage());
        result.setCode(ex.getCode());
        result.setTraceId(TraceIdUtil.getTraceId());
        return result;
    }

    @ExceptionHandler({MethodArgumentNotValidException.class, BindException.class, ConstraintViolationException.class, HttpMessageNotReadableException.class})
    public Result<Void> handleValidation(Exception ex) {
        log.warn("ValidationException", ex);
        String msg = ExceptionMessageResolver.resolve(ex);
        Result<Void> result = Result.fail(ErrorCode.PARAM_ERROR, msg);
        result.setTraceId(TraceIdUtil.getTraceId());
        return result;
    }

    @ExceptionHandler(NotLoginException.class)
    public Result<Void> handleNotLogin(NotLoginException ex) {
        log.warn("NotLoginException", ex);
        Result<Void> result = Result.fail(ErrorCode.UNAUTHORIZED, ex.getMessage());
        result.setTraceId(TraceIdUtil.getTraceId());
        return result;
    }

    @ExceptionHandler({NotRoleException.class, NotPermissionException.class})
    public Result<Void> handleNoAuth(RuntimeException ex) {
        log.warn("NoAuthException", ex);
        Result<Void> result = Result.fail(ErrorCode.FORBIDDEN, ex.getMessage());
        result.setTraceId(TraceIdUtil.getTraceId());
        return result;
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handleException(Exception ex) {
        log.error("UnhandledException", ex);
        Result<Void> result = Result.fail(ErrorCode.SYSTEM_ERROR, ErrorCode.SYSTEM_ERROR.getMessage());
        result.setTraceId(TraceIdUtil.getTraceId());
        return result;
    }
}
