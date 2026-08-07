package com.jiege.demo.entity;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 登录日志实体
 * 用于记录用户登录行为
 */
@Data
@TableName("sys_login_log")
public class LoginLog {


    /**
     * 日志ID
     */
    private Long id;


    /**
     * 用户ID
     */
    private Long userId;


    /**
     * 登录用户名
     */
    private String username;


    /**
     * 登录状态
     * 1成功
     * 0失败
     */
    private Integer loginStatus;


    /**
     * 登录IP
     */
    private String loginIp;


    /**
     * 登录描述
     */
    private String loginMessage;


    /**
     * 创建时间
     */
    private LocalDateTime createTime;

}
