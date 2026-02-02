package com.example.backend.system.service;

import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.system.model.dto.UserCreateRequest;
import com.example.backend.system.model.dto.UserRoleUpdateRequest;
import com.example.backend.system.model.dto.UserUpdateRequest;
import com.example.backend.system.model.entity.SysUser;
import com.example.backend.system.model.vo.UserDetailResponse;

public interface UserService {
    PageResponse<SysUser> page(PageRequest request, String username);

    SysUser create(UserCreateRequest request);

    SysUser update(Long id, UserUpdateRequest request);

    void delete(Long id);

    UserDetailResponse detail(Long id);

    void updateRoles(Long id, UserRoleUpdateRequest request);
}
