package com.jiege.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiege.demo.entity.LoginLog;
import org.apache.ibatis.annotations.Mapper;

/**
 * 登录日志Mapper
 *
 * 当前只使用MyBatis-Plus基础CRUD
 */
@Mapper
public interface LoginLogMapper
        extends BaseMapper<LoginLog> {


}