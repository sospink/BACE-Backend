package com.example.backend.system.model.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class UserUpdateRequest {
    @NotBlank
    private String nickname;

    @NotNull
    private Integer status;
}
