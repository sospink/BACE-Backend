package com.example.backend.system.service.impl;

import cn.dev33.satoken.stp.StpInterface;
import com.example.backend.system.mapper.SysUserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class SaTokenPermissionImpl implements StpInterface {

    private final SysUserMapper sysUserMapper;

    @Autowired
    public SaTokenPermissionImpl(SysUserMapper sysUserMapper) {
        this.sysUserMapper = sysUserMapper;
    }

    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        if (loginId == null) {
            return Collections.emptyList();
        }
        return sysUserMapper.selectPermissionCodesByUserId(Long.valueOf(loginId.toString()));
    }

    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        if (loginId == null) {
            return Collections.emptyList();
        }
        return sysUserMapper.selectRoleCodesByUserId(Long.valueOf(loginId.toString()));
    }
}
