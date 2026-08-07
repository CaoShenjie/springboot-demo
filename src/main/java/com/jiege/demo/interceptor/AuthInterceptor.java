package com.jiege.demo.interceptor;

import com.jiege.demo.common.UserContext;
import com.jiege.demo.service.UserPermissionCacheService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class AuthInterceptor
        implements HandlerInterceptor {



    private final UserPermissionCacheService
            userPermissionCacheService;



    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ){

        /**
         * 1. 获取token
         */
        String token =
                request.getHeader("Authorization");



        /**
         * 2. 解析token获取userId
         *
         * 暂时先写模拟
         */
        Long userId = 1L;



        /**
         * 3. 保存用户信息
         */
        UserContext.setUserId(userId);



        /**
         * 4. 查询权限
         */
        Set<String> permissions =
                userPermissionCacheService
                        .getPermissions(userId);



        /**
         * 5. 保存权限
         */
        UserContext.setPermissions(
                permissions
        );



        return true;

    }



    @Override
    public void afterCompletion(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler,
            Exception ex
    ){

        UserContext.clear();

    }

}
