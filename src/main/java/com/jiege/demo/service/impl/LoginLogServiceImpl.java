package com.jiege.demo.service.impl;

import com.jiege.demo.entity.LoginLog;
import com.jiege.demo.mapper.LoginLogMapper;
import com.jiege.demo.service.LoginLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 登录日志实现类
 */
@Service
@RequiredArgsConstructor
public class LoginLogServiceImpl
        implements LoginLogService {


    private final LoginLogMapper loginLogMapper;



    /**
     * 保存登录日志
     */
    @Override
    public void saveLog(
            Long userId,
            String username,
            Integer status,
            String ip,
            String message
    ){


        LoginLog log =
                new LoginLog();


        log.setUserId(
                userId
        );


        log.setUsername(
                username
        );


        log.setLoginStatus(
                status
        );


        log.setLoginIp(
                ip
        );


        log.setLoginMessage(
                message
        );


        loginLogMapper.insert(
                log
        );

    }

}