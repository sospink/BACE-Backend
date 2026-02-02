package com.example.backend.chain.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class EntryQueryRequest {
    @NotBlank
    private String bizKey;
    @NotBlank
    private String method;
    @NotBlank
    private String dataHex;
}
