package com.example.backend.common.idempotency;

import cn.hutool.cache.CacheUtil;
import cn.hutool.cache.impl.TimedCache;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.HandlerInterceptor;

import javax.annotation.PostConstruct;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.concurrent.TimeUnit;

@Component
public class IdempotencyInterceptor implements HandlerInterceptor {

    private final TimedCache<String, String> cache;

    @Value("${app.idempotency.enabled:false}")
    private boolean enabled;

    public IdempotencyInterceptor(@Value("${app.idempotency.ttl-seconds:60}") long ttlSeconds) {
        this.cache = CacheUtil.newTimedCache(TimeUnit.SECONDS.toMillis(ttlSeconds));
    }

    @PostConstruct
    public void init() {
        cache.schedulePrune(10_000);
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        if (!enabled) {
            return true;
        }
        String method = request.getMethod();
        if ("GET".equalsIgnoreCase(method)) {
            return true;
        }
        String key = request.getHeader("Idempotency-Key");
        if (!StringUtils.hasText(key)) {
            return true;
        }
        String cacheKey = method + ":" + request.getRequestURI() + ":" + key;
        if (cache.get(cacheKey) != null) {
            throw new BizException(ErrorCode.REPEAT_REQUEST, "重复请求");
        }
        cache.put(cacheKey, "1");
        return true;
    }
}
