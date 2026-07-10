package com.jiege.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jiege.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
