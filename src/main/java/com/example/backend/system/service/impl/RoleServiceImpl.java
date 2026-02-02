package com.example.backend.system.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.exception.BizException;
import com.example.backend.common.model.ErrorCode;
import com.example.backend.common.model.PageRequest;
import com.example.backend.common.model.PageResponse;
import com.example.backend.system.mapper.SysRoleMapper;
import com.example.backend.system.model.dto.RoleCreateRequest;
import com.example.backend.system.model.dto.RoleUpdateRequest;
import com.example.backend.system.model.entity.SysRole;
import com.example.backend.system.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

@Service
public class RoleServiceImpl implements RoleService {

    private final SysRoleMapper sysRoleMapper;

    @Autowired
    public RoleServiceImpl(SysRoleMapper sysRoleMapper) {
        this.sysRoleMapper = sysRoleMapper;
    }

    @Override
    public PageResponse<SysRole> page(PageRequest request, String code) {
        Page<SysRole> page = new Page<SysRole>(request.getPage(), request.getSize());
        QueryWrapper<SysRole> wrapper = new QueryWrapper<SysRole>().eq("deleted", 0);
        if (StringUtils.hasText(code)) {
            wrapper.like("code", code);
        }
        IPage<SysRole> result = sysRoleMapper.selectPage(page, wrapper);
        return new PageResponse<SysRole>(result.getTotal(), result.getCurrent(), result.getSize(), result.getRecords());
    }

    @Override
    public SysRole create(RoleCreateRequest request) {
        SysRole exist = sysRoleMapper.selectOne(new QueryWrapper<SysRole>().eq("code", request.getCode()));
        if (exist != null) {
            throw new BizException(ErrorCode.BIZ_ERROR, "角色编码已存在");
        }
        SysRole role = new SysRole();
        role.setCode(request.getCode());
        role.setName(request.getName());
        role.setDeleted(0);
        sysRoleMapper.insert(role);
        return role;
    }

    @Override
    public SysRole update(Long id, RoleUpdateRequest request) {
        SysRole role = sysRoleMapper.selectById(id);
        if (role == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "角色不存在");
        }
        role.setName(request.getName());
        sysRoleMapper.updateById(role);
        return role;
    }

    @Override
    public void delete(Long id) {
        SysRole role = sysRoleMapper.selectById(id);
        if (role == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "角色不存在");
        }
        sysRoleMapper.deleteById(id);
    }

    @Override
    public SysRole detail(Long id) {
        SysRole role = sysRoleMapper.selectById(id);
        if (role == null) {
            throw new BizException(ErrorCode.NOT_FOUND, "角色不存在");
        }
        return role;
    }
}
