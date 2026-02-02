package com.example.backend.chain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class RegistryRegisterRequest {
    private String bizKey;
    private String bizKeyText;
    @NotBlank
    private String contractAddress;
    private boolean active = true;
}
