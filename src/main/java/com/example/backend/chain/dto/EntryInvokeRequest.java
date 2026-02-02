package com.example.backend.chain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class EntryInvokeRequest {
    @NotBlank
    private String bizKey;
    @NotBlank
    private String method;
    @NotBlank
    private String dataHex;
    private boolean useSign = false;
}
