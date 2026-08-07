package com.jiege.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.jiege.demo.common.ErrorCodeEnum;
import com.jiege.demo.common.LoginStatusEnum;
import com.jiege.demo.common.UserStatusEnum;
import com.jiege.demo.config.PasswordConfig;
import com.jiege.demo.dto.LoginDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.exception.BusinessException;
import com.jiege.demo.mapper.UserMapper;
import com.jiege.demo.service.*;
import com.jiege.demo.utils.JwtUtil;
import com.jiege.demo.vo.LoginVO;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthServiceImpl
        implements AuthService {

    private final UserMapper userMapper;

    private final JwtUtil jwtUtil;

    private final BCryptPasswordEncoder passwordEncoder;

    private final HttpServletRequest request;

    /**
     * 用户权限服务
     */
    private final UserPermissionService userPermissionService;
    /**
     * 用户权限缓存服务
     */
    private final UserPermissionCacheService
            userPermissionCacheService;
    /**
     * 登录日志服务
     */
    private final LoginLogService loginLogService;

    /**
     * 登录安全服务
     */
    private final LoginSecurityService loginSecurityService;
    @Override
    public LoginVO login(
            LoginDTO dto
    ) {
        String requestIp =
                request.getRemoteAddr();

        // 查询用户
        User user =
                userMapper.selectOne(

                        new LambdaQueryWrapper<User>()

                                .eq(
                                        User::getUsername,
                                        dto.getUsername()
                                )

                );


        if (user == null) {
            loginLogService.saveLog(
                    null,
                    dto.getUsername(),
                    LoginStatusEnum.FAIL.getCode(),
                    requestIp,
                    "用户不存在"
            );
            throw new BusinessException(
                    ErrorCodeEnum.LOGIN_ERROR
            );

        }
        /*
        判断是否锁定

            ↓

        锁定直接拒绝*/
        if(
                loginSecurityService.isLocked(
                        dto.getUsername()
                )
        ){
            loginLogService.saveLog(
                    null,
                    dto.getUsername(),
                    LoginStatusEnum.FAIL.getCode(),
                    requestIp,
                    "账号已锁定"
            );
            throw new BusinessException(
                    ErrorCodeEnum.ACCOUNT_LOCKED
            );

        }

        // 校验密码

        boolean result =
                passwordEncoder.matches(
                        dto.getPassword(),
                        user.getPassword()
                );


        if (!result) {
            //密码错误增加次数
            loginSecurityService.recordFail(
                    dto.getUsername()
            );
            //登录日志
            loginLogService.saveLog(
                    user.getId(),
                    user.getUsername(),
                    LoginStatusEnum.FAIL.getCode(),
                    requestIp,
                    "密码错误"
            );
            throw new BusinessException(
                    ErrorCodeEnum.LOGIN_ERROR
            );

        }
        /**
         * 判断用户状态
         */
        if(
                user.getStatus()
                        .equals(
                                UserStatusEnum.DISABLE.getCode()
                        )
        ){
            loginLogService.saveLog(
                    user.getId(),
                    user.getUsername(),
                    LoginStatusEnum.FAIL.getCode(),
                    requestIp,
                    "用户已禁用"
            );
            throw new BusinessException(
                    ErrorCodeEnum.USER_DISABLED
            );

        }

        // 创建Token

        String token =
                jwtUtil.generateToken(
                        user.getId(),
                        user.getUsername()
                );
        //登录成功清除失败次数
        loginSecurityService.clearFail(
                user.getUsername()
        );
        // 查询权限
        Set<String> permissions =
                userPermissionCacheService
                        .getPermissions(user.getId());
        LoginVO vo =
                new LoginVO();

        vo.setToken(token);

        vo.setUserId(
                user.getId()
        );

        vo.setUsername(
                user.getUsername()
        );


        vo.setRoles(
                userPermissionService
                        .getRoleCodes(user.getId())
        );

        vo.setPermissions(permissions);
        try{

            loginLogService.saveLog(
                    user.getId(),
                    user.getUsername(),
                    LoginStatusEnum.SUCCESS.getCode(),
                    requestIp,
                    "登录成功"
            );
        }catch(Exception e){

            log.error(
                    "登录日志保存失败",
                    e
            );

        }

        return vo;

    }

}
