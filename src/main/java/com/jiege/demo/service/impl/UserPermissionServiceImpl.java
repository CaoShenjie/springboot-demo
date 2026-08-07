package com.jiege.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jiege.demo.entity.Permission;
import com.jiege.demo.entity.Role;
import com.jiege.demo.entity.RolePermission;
import com.jiege.demo.entity.UserRole;
import com.jiege.demo.mapper.PermissionMapper;
import com.jiege.demo.mapper.RoleMapper;
import com.jiege.demo.mapper.RolePermissionMapper;
import com.jiege.demo.mapper.UserRoleMapper;
import com.jiege.demo.service.UserPermissionCacheService;
import com.jiege.demo.service.UserPermissionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class UserPermissionServiceImpl implements UserPermissionService {

    private final UserRoleMapper userRoleMapper;

    private final RoleMapper roleMapper;

    private final RolePermissionMapper rolePermissionMapper;

    private final UserPermissionCacheService cacheService;

    private final PermissionMapper permissionMapper;
    @Override
    public List<String> getRoleCodes(Long userId) {
        List<UserRole> list =
                userRoleMapper.selectList(
                        new LambdaQueryWrapper<UserRole>()
                                .eq(
                                        UserRole::getUserId,
                                        userId
                                )
                );


        List<Long> roleIds =
                list.stream()
                        .map(UserRole::getRoleId)
                        .toList();


        if(roleIds.isEmpty()){

            return Collections.emptyList();

        }


        return roleMapper.selectBatchIds(roleIds)
                .stream()
                .map(Role::getRoleCode)
                .toList();
    }

    /*@Override
    public List<String> getPermissionCodes(Long userId) {
        List<RolePermission> list =
                rolePermissionMapper.selectList(
                        new LambdaQueryWrapper<RolePermission>()
                                .eq(
                                        RolePermission::getRoleId,
                                        userId
                                )
                );


        List<Long> roleIds =
                list.stream()
                        .map(RolePermission::getRoleId)
                        .toList();


        if(roleIds.isEmpty()){

            return Collections.emptyList();

        }


        return permissionMapper.selectBatchIds(roleIds)
                .stream()
                .map(Permission::getPermissionCode)
                .toList();

    }*/
    @Override
    public List<String> getPermissionCodes(Long userId) {


        // 1. 查询用户角色

        List<Long> roleIds =
                userRoleMapper.selectList(
                                new LambdaQueryWrapper<UserRole>()
                                        .eq(
                                                UserRole::getUserId,
                                                userId
                                        )
                        )
                        .stream()
                        .map(UserRole::getRoleId)
                        .toList();


        if(roleIds.isEmpty()){

            return Collections.emptyList();

        }



        // 2. 根据角色查询权限关系

        List<Long> permissionIds =
                rolePermissionMapper.selectList(
                                new LambdaQueryWrapper<RolePermission>()
                                        .in(
                                                RolePermission::getRoleId,
                                                roleIds
                                        )
                        )
                        .stream()
                        .map(RolePermission::getPermissionId)
                        .toList();



        if(permissionIds.isEmpty()){

            return Collections.emptyList();

        }



        // 3. 查询权限编码

        return permissionMapper.selectBatchIds(permissionIds)
                .stream()
                .map(Permission::getPermissionCode)
                .toList();

    }
    @Override
    public Set<String> getUserPermissions(Long userId){

        return cacheService.getPermissions(userId);

    }
}
