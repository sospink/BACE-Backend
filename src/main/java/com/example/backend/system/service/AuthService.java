package com.example.backend.system.service;

import com.example.backend.system.model.dto.LoginRequest;
import com.example.backend.system.model.vo.LoginResponse;
import com.example.backend.system.model.vo.UserInfo;

public interface AuthService {
    LoginResponse login(LoginRequest request);

    void logout();

    UserInfo currentUser();
}
