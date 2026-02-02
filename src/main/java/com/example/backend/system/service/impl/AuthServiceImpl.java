package com.example.backend.system.service.impl;

import cn.dev33.satoken.stp.StpUtil;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import com.example.backend.system.mapper.SysUserMapper;
import com.example.backend.system.model.dto.LoginRequest;
import com.example.backend.system.model.entity.SysUser;
import com.example.backend.system.model.vo.LoginResponse;
import com.example.backend.system.model.vo.UserInfo;
import com.example.backend.system.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {

    private final SysUserMapper sysUserMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public AuthServiceImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }

    @Override
    public LoginResponse login(LoginRequest request) {
        SysUser user = sysUserMapper.selectByUsername(request.getUsername());
        if (user == null || user.getStatus() == null || user.getStatus() != 1) {
            throw new BizException(ErrorCode.BIZ_ERROR, "用户名或密码错误");
        }
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BizException(ErrorCode.BIZ_ERROR, "用户名或密码错误");
        }
        StpUtil.login(user.getId());
        String token = StpUtil.getTokenValue();
        List<String> roles = sysUserMapper.selectRoleCodesByUserId(user.getId());
        List<String> permissions = sysUserMapper.selectPermissionCodesByUserId(user.getId());
        UserInfo info = new UserInfo(user.getId(), user.getUsername(), user.getNickname(), user.getStatus());
        return new LoginResponse(token, info, roles, permissions);
    }

    @Override
    public void logout() {
        StpUtil.logout();
    }

    @Override
    public UserInfo currentUser() {
        Long userId = StpUtil.getLoginIdAsLong();
        SysUser user = sysUserMapper.selectById(userId);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }
        return new UserInfo(user.getId(), user.getUsername(), user.getNickname(), user.getStatus());
    }
}
