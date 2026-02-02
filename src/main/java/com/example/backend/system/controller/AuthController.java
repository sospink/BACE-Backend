package com.example.backend.system.controller;

import cn.dev33.satoken.annotation.SaCheckLogin;
import com.example.backend.common.model.Result;
import com.example.backend.system.model.dto.LoginRequest;
import com.example.backend.system.model.vo.LoginResponse;
import com.example.backend.system.model.vo.UserInfo;
import com.example.backend.system.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/auth")
@Validated
public class AuthController {

    private final AuthService authService;

    @Autowired
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public Result<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return Result.success(authService.login(request));
    }

    @PostMapping("/logout")
    @SaCheckLogin
    public Result<Void> logout() {
        authService.logout();
        return Result.success(null);
    }

    @GetMapping("/me")
    @SaCheckLogin
    public Result<UserInfo> me() {
        return Result.success(authService.currentUser());
    }
}
