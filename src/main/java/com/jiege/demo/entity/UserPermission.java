package com.jiege.demo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("user_permission")
public class UserPermission {
    private Long id;


    private Long userId;


    private String permissionCode;
}
