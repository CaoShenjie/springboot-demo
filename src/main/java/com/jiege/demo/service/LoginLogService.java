package com.jiege.demo.service;

/**
 * 登录日志服务
 */
public interface LoginLogService {


    /**
     * 保存登录日志
     *
     * @param userId 用户ID
     * @param username 用户名
     * @param status 登录状态
     * @param ip 登录IP
     * @param message 登录描述
     */
    void saveLog(
            Long userId,
            String username,
            Integer status,
            String ip,
            String message
    );

}
