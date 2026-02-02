package com.example.backend.common.trace;

import cn.hutool.core.util.IdUtil;
import org.slf4j.MDC;

public final class TraceIdUtil {
    public static final String TRACE_ID = "traceId";

    private TraceIdUtil() {
    }

    public static String getTraceId() {
        return MDC.get(TRACE_ID);
    }

    public static String createTraceId() {
        return IdUtil.fastSimpleUUID();
    }
}
