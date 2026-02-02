package com.example.backend.common.config;

import org.springframework.stereotype.Component;

@Component
public class NoopDataPermissionHandler implements DataPermissionHandler {
    @Override
    public String apply(String originalSql) {
        return originalSql;
    }
}
