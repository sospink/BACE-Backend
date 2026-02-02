package com.example.backend.system.controller;

import cn.dev33.satoken.annotation.SaCheckRole;
import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.common.model.Result;
import com.example.backend.system.model.dto.RoleCreateRequest;
import com.example.backend.system.model.dto.RoleUpdateRequest;
import com.example.backend.system.model.entity.SysRole;
import com.example.backend.system.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/system/roles")
@Validated
public class RoleController {

    private final RoleService roleService;

    @Autowired
    public RoleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @GetMapping
    @SaCheckRole("ADMIN")
    public Result<PageResponse<SysRole>> page(@Valid PageRequest request,
                                              @RequestParam(value = "code", required = false) String code) {
        return Result.success(roleService.page(request, code));
    }

    @PostMapping
    @SaCheckRole("ADMIN")
    public Result<SysRole> create(@Valid @RequestBody RoleCreateRequest request) {
        return Result.success(roleService.create(request));
    }

    @PutMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<SysRole> update(@PathVariable Long id, @Valid @RequestBody RoleUpdateRequest request) {
        return Result.success(roleService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<Void> delete(@PathVariable Long id) {
        roleService.delete(id);
        return Result.success(null);
    }

    @GetMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<SysRole> detail(@PathVariable Long id) {
        return Result.success(roleService.detail(id));
    }
}
