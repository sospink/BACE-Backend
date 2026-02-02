package com.example.backend.system.controller;

import cn.dev33.satoken.annotation.SaCheckRole;
import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.common.model.Result;
import com.example.backend.system.model.dto.UserCreateRequest;
import com.example.backend.system.model.dto.UserRoleUpdateRequest;
import com.example.backend.system.model.dto.UserUpdateRequest;
import com.example.backend.system.model.entity.SysUser;
import com.example.backend.system.model.vo.UserDetailResponse;
import com.example.backend.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/system/users")
@Validated
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @SaCheckRole("ADMIN")
    public Result<PageResponse<SysUser>> page(@Valid PageRequest request,
                                              @RequestParam(value = "username", required = false) String username) {
        return Result.success(userService.page(request, username));
    }

    @PostMapping
    @SaCheckRole("ADMIN")
    public Result<SysUser> create(@Valid @RequestBody UserCreateRequest request) {
        return Result.success(userService.create(request));
    }

    @PutMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<SysUser> update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        return Result.success(userService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return Result.success(null);
    }

    @GetMapping("/{id}")
    @SaCheckRole("ADMIN")
    public Result<UserDetailResponse> detail(@PathVariable Long id) {
        return Result.success(userService.detail(id));
    }

    @PostMapping("/{id}/roles")
    @SaCheckRole("ADMIN")
    public Result<Void> updateRoles(@PathVariable Long id, @Valid @RequestBody UserRoleUpdateRequest request) {
        userService.updateRoles(id, request);
        return Result.success(null);
    }
}
