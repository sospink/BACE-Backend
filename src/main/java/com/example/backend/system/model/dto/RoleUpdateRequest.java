package com.example.backend.system.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;

@Data
public class RoleUpdateRequest {
    @NotBlank
    private String name;
}
