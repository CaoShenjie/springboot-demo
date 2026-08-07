package com.jiege.demo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sys_permission")
public class Permission {
    private Long id;


    private String permissionName;


    private String permissionCode;

}
