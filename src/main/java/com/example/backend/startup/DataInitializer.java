package com.example.backend.startup;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.example.backend.system.mapper.SysPermissionMapper;
import com.example.backend.system.mapper.SysRoleMapper;
import com.example.backend.system.mapper.SysRolePermissionMapper;
import com.example.backend.system.mapper.SysUserMapper;
import com.example.backend.system.mapper.SysUserRoleMapper;
import com.example.backend.system.model.entity.SysPermission;
import com.example.backend.system.model.entity.SysRole;
import com.example.backend.system.model.entity.SysUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Profile;
import org.springframework.core.annotation.Order;
import org.springframework.core.Ordered;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
@DependsOn("flyway")
@Order(Ordered.LOWEST_PRECEDENCE)
public class DataInitializer implements CommandLineRunner {

    private final SysUserMapper sysUserMapper;
    private final SysRoleMapper sysRoleMapper;
    private final SysPermissionMapper sysPermissionMapper;
    private final SysUserRoleMapper sysUserRoleMapper;
    private final SysRolePermissionMapper sysRolePermissionMapper;

    @Value("${app.init-data.enabled:true}")
    private boolean enabled;

    @Autowired
    public DataInitializer(SysUserMapper sysUserMapper,
                           SysRoleMapper sysRoleMapper,
                           SysPermissionMapper sysPermissionMapper,
                           SysUserRoleMapper sysUserRoleMapper,
                           SysRolePermissionMapper sysRolePermissionMapper) {
        this.sysUserMapper = sysUserMapper;
        this.sysRoleMapper = sysRoleMapper;
        this.sysPermissionMapper = sysPermissionMapper;
        this.sysUserRoleMapper = sysUserRoleMapper;
        this.sysRolePermissionMapper = sysRolePermissionMapper;
    }

    @Override
    public void run(String... args) {
        if (!enabled) {
            return;
        }
        SysUser exist = sysUserMapper.selectByUsername("admin");
        if (exist != null) {
            return;
        }
        SysRole role = getOrCreateRole("ADMIN", "管理员");
        SysPermission admin = getOrCreatePermission("system:admin", "系统管理");

        SysUser user = new SysUser();
        user.setUsername("admin");
        user.setNickname("管理员");
        user.setStatus(1);
        user.setPassword(new BCryptPasswordEncoder().encode("admin123"));
        user.setDeleted(0);
        sysUserMapper.insert(user);

        sysUserRoleMapper.insert(user.getId(), role.getId());
        sysRolePermissionMapper.insert(role.getId(), admin.getId());
    }

    private SysRole getOrCreateRole(String code, String name) {
        SysRole role = sysRoleMapper.selectOne(new QueryWrapper<SysRole>().eq("code", code));
        if (role != null) {
            return role;
        }
        role = new SysRole();
        role.setCode(code);
        role.setName(name);
        role.setDeleted(0);
        sysRoleMapper.insert(role);
        return role;
    }

    private SysPermission getOrCreatePermission(String code, String name) {
        SysPermission permission = sysPermissionMapper.selectOne(new QueryWrapper<SysPermission>().eq("code", code));
        if (permission != null) {
            return permission;
        }
        permission = new SysPermission();
        permission.setCode(code);
        permission.setName(name);
        permission.setDeleted(0);
        sysPermissionMapper.insert(permission);
        return permission;
    }
}
