package com.jiege.demo.service;

import java.util.Set;

public interface UserPermissionCacheService {
    /**
     * 获取用户权限
     */
    Set<String> getPermissions(Long userId);



    /**
     * 删除用户权限缓存
     */
    void clearPermissionCache(Long userId);
}