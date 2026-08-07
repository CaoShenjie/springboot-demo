package com.jiege.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jiege.demo.constant.RedisKeyConstants;
import com.jiege.demo.entity.UserPermission;
import com.jiege.demo.mapper.UserPermissionMapper;
import com.jiege.demo.service.UserPermissionCacheService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserPermissionCacheServiceImpl implements UserPermissionCacheService {

    private final RedisTemplate<String,Object> redisTemplate;


    private final UserPermissionMapper userPermissionMapper;

    @Override
    public Set<String> getPermissions(Long userId) {


        String key =
                RedisKeyConstants.USER_PERMISSION
                        + userId;
        // 1.查询Redis

        Object cache =
                redisTemplate.opsForValue()
                        .get(key);

        if(cache != null){
            log.info(
                    "Redis命中用户权限缓存,userId={}",
                    userId
            );
            log.info(
                    "Redis命中用户权限缓存,cache={}",
                    cache
            );
            /*return new HashSet<>(
                    (Set<String>) cache
            );*/
            return new HashSet<>(
                    (List<String>) cache
            );

        }
        // 2.Redis不存在，查询数据库

        log.info(
                "Redis未命中，查询数据库,userId={}",
                userId
        );
        Set<String> permissions =new HashSet<>(userPermissionMapper
                .selectPermissionCodesByUserId(userId));
        
        // 3.写入Redis
        redisTemplate.opsForValue()
                .set(
                        key,
                        permissions,
                        Duration.ofMinutes(30)
                );


        return permissions;

    }

    @Override
    public void clearPermissionCache(Long userId) {
        String key =
                RedisKeyConstants.USER_PERMISSION
                        + userId;


        redisTemplate.delete(key);
    }
}
