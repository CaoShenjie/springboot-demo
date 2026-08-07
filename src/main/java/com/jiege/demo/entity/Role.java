package com.jiege.demo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_role")
public class Role {
    private Long id;


    /**
     * 角色名称
     */
    private String roleName;


    /**
     * 角色编码
     */
    private String roleCode;
}
