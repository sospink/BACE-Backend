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
@Table(name = "sys_permission")
@TableName("sys_permission")
public class SysPermission extends BaseEntity {

    @TableField("code")
    @Column(name = "code")
    private String code;

    @TableField("name")
    @Column(name = "name")
    private String name;
}
