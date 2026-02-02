package com.example.backend.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.system.mapper.SysUserMapper;
import com.example.backend.system.mapper.SysUserRoleMapper;
import com.example.backend.system.model.dto.UserCreateRequest;
import com.example.backend.system.model.dto.UserRoleUpdateRequest;
import com.example.backend.system.model.dto.UserUpdateRequest;
import com.example.backend.system.model.entity.SysUser;
import com.example.backend.system.model.vo.UserDetailResponse;
import com.example.backend.system.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final SysUserMapper sysUserMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Autowired
    public UserServiceImpl(SysUserMapper sysUserMapper, SysUserRoleMapper sysUserRoleMapper) {
        this.sysUserMapper = sysUserMapper;
        this.sysUserRoleMapper = sysUserRoleMapper;
    }

    @Override
    public PageResponse<SysUser> page(PageRequest request, String username) {
        Page<SysUser> page = new Page<SysUser>(request.getPage(), request.getSize());
        QueryWrapper<SysUser> wrapper = new QueryWrapper<SysUser>().eq("deleted", 0);
        if (StringUtils.hasText(username)) {
            wrapper.like("username", username);
        }
        IPage<SysUser> result = sysUserMapper.selectPage(page, wrapper);
        return new PageResponse<SysUser>(result.getTotal(), result.getCurrent(), result.getSize(), result.getRecords());
    }

    @Override
    public SysUser create(UserCreateRequest request) {
        SysUser exist = sysUserMapper.selectByUsername(request.getUsername());
        if (exist != null) {
            throw new BizException(ErrorCode.BIZ_ERROR, "用户名已存在");
        }
        SysUser user = new SysUser();
        user.setUsername(request.getUsername());
        user.setNickname(request.getNickname());
        user.setStatus(request.getStatus());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setDeleted(0);
        sysUserMapper.insert(user);
        return user;
    }

    @Override
    public SysUser update(Long id, UserUpdateRequest request) {
        SysUser user = sysUserMapper.selectById(id);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }
        user.setNickname(request.getNickname());
        user.setStatus(request.getStatus());
        sysUserMapper.updateById(user);
        return user;
    }

    @Override
    public void delete(Long id) {
        SysUser user = sysUserMapper.selectById(id);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }
        sysUserMapper.deleteById(id);
    }

    @Override
    public UserDetailResponse detail(Long id) {
        SysUser user = sysUserMapper.selectById(id);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }
        List<String> roles = sysUserMapper.selectRoleCodesByUserId(id);
        return new UserDetailResponse(user.getId(), user.getUsername(), user.getNickname(), user.getStatus(), roles);
    }

    @Override
    public void updateRoles(Long id, UserRoleUpdateRequest request) {
        SysUser user = sysUserMapper.selectById(id);
        if (user == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "用户不存在");
        }
        sysUserRoleMapper.deleteByUserId(id);
        for (Long roleId : request.getRoleIds()) {
            sysUserRoleMapper.insert(id, roleId);
        }
    }
}
