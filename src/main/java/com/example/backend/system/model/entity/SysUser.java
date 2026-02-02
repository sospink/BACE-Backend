package com.example.backend.system.model.entity;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.example.backend.common.model.BaseEntity;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Table;

@Data
@Entity
@Table(name = "sys_user")
@TableName("sys_user")
public class SysUser extends BaseEntity {

    @TableField("username")
    @Column(name = "username")
    private String username;

    @TableField("password")
    @Column(name = "password")
    private String password;

    @TableField("nickname")
    @Column(name = "nickname")
    private String nickname;

    @TableField("status")
    @Column(name = "status")
    private Integer status;
}
