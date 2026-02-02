package com.example.backend.common.model;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import java.time.LocalDateTime;

@Data
@MappedSuperclass
public class BaseEntity {

    @Id
    @TableId(type = IdType.ASSIGN_ID)
    @Column(name = "id")
    private Long id;

    @TableField(fill = FieldFill.INSERT)
    @Column(name = "create_time")
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Column(name = "update_time")
    private LocalDateTime updateTime;

    @TableField(fill = FieldFill.INSERT)
    @Column(name = "create_by")
    private Long createBy;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    @Column(name = "update_by")
    private Long updateBy;

    @TableLogic
    @Column(name = "deleted")
    private Integer deleted;
}
