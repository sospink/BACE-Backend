package com.example.backend.system.model.dto;

import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.util.List;

@Data
public class UserRoleUpdateRequest {
    @NotEmpty
    private List<Long> roleIds;
}
