package com.jiege.demo.service;

import java.util.List;
import java.util.Set;

public interface UserPermissionService {
    //查询角色
    List<String> getRoleCodes(
            Long userId
    );

    //获取对应权限
    List<String> getPermissionCodes(
            Long userId
    );

    Set<String> getUserPermissions(Long userId);
}
