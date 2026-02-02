package com.example.backend.chain.config;

import lombok.Data;

@Data
public class AutoRegisterItem {
    private String bizKey;
    private String bizKeyText;
    private String contractAddress;
    private boolean active = true;
}
