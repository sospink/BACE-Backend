package com.example.backend.common.util;

import cn.hutool.json.JSONUtil;

import java.util.HashMap;
import java.util.Map;

public final class SensitiveUtil {
    private static final String MASK = "***";

    private SensitiveUtil() {
    }

    public static String mask(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            String json = JSONUtil.toJsonStr(obj);
            Map<String, Object> map = JSONUtil.toBean(json, HashMap.class);
            if (map.containsKey("password")) {
                map.put("password", MASK);
            }
            return JSONUtil.toJsonStr(map);
        } catch (Exception ex) {
            return String.valueOf(obj);
        }
    }
}
