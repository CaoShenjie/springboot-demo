package com.jiege.demo.service;

/**
 * 登录安全服务
 *
 * 负责：
 * 1. 登录失败次数记录
 * 2. 账号锁定判断
 */
public interface LoginSecurityService {


    /**
     * 判断账号是否被锁定
     *
     * @param username 用户名
     * @return true 已锁定
     */
    boolean isLocked(
            String username
    );



    /**
     * 登录失败记录
     *
     * @param username 用户名
     */
    void recordFail(
            String username
    );



    /**
     * 登录成功清除失败记录
     *
     * @param username 用户名
     */
    void clearFail(
            String username
    );


}
