package com.jiege.demo.service.impl;

import com.jiege.demo.service.LoginSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

/**
 * 登录安全实现类
 *
 * 使用Redis实现：
 * 登录失败次数限制
 */
@Service
@RequiredArgsConstructor
public class LoginSecurityServiceImpl
        implements LoginSecurityService {


    private final RedisTemplate<String,Object>
            redisTemplate;



    /**
     * 最大失败次数
     */
    private static final int MAX_FAIL_COUNT = 5;



    /**
     * 失败记录有效时间
     *
     * 10分钟
     */
    private static final long FAIL_EXPIRE_TIME = 10;



    /**
     * 锁定时间
     *
     * 10分钟
     */
    private static final long LOCK_TIME = 10;



    private String failKey(
            String username
    ){

        return "login:fail:"
                + username;

    }



    private String lockKey(
            String username
    ){

        return "login:lock:"
                + username;

    }



    /**
     * 判断账号是否锁定
     */
    @Override
    public boolean isLocked(
            String username
    ){

        Boolean result =
                redisTemplate.hasKey(
                        lockKey(username)
                );


        return Boolean.TRUE.equals(result);

    }




    /**
     * 登录失败次数+1
     */
    @Override
    public void recordFail(
            String username
    ){


        String key =
                failKey(username);



        Integer count =
                (Integer)
                        redisTemplate.opsForValue()
                                .get(key);



        if(count == null){

            count = 0;

        }


        count++;



        redisTemplate.opsForValue()
                .set(
                        key,
                        count,
                        FAIL_EXPIRE_TIME,
                        TimeUnit.MINUTES
                );



        /**
         * 达到最大失败次数
         */
        if(count >= MAX_FAIL_COUNT){


            redisTemplate.opsForValue()
                    .set(
                            lockKey(username),
                            true,
                            LOCK_TIME,
                            TimeUnit.MINUTES
                    );

        }


    }




    /**
     * 登录成功清理失败次数
     */
    @Override
    public void clearFail(
            String username
    ){

        redisTemplate.delete(
                failKey(username)
        );

    }


}
