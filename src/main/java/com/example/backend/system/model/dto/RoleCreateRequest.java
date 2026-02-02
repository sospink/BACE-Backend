package com.example.backend.system.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class RoleCreateRequest {
    @NotBlank
    private String code;

    @NotBlank
    private String name;
}
