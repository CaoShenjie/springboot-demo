package com.jiege.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 密码加密配置
 *
 * 提供BCrypt密码加密器
 */
@Configuration
public class PasswordConfig {



    /**
     * BCrypt密码编码器
     *
     * 用于：
     * 1. 注册时密码加密
     * 2. 登录时密码匹配
     */
    @Bean
    public BCryptPasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();

    }


}
