package com.jiege.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiege.demo.entity.RolePermission;
import com.jiege.demo.entity.UserPermission;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Set;

@Mapper
public interface UserPermissionMapper extends BaseMapper<UserPermission> {
    List<String> selectPermissionCodesByUserId(Long userId);
}
