package com.example.backend.system.service;

import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.system.model.dto.RoleCreateRequest;
import com.example.backend.system.model.dto.RoleUpdateRequest;
import com.example.backend.system.model.entity.SysRole;

public interface RoleService {
    PageResponse<SysRole> page(PageRequest request, String code);

    SysRole create(RoleCreateRequest request);

    SysRole update(Long id, RoleUpdateRequest request);

    void delete(Long id);

    SysRole detail(Long id);
}
