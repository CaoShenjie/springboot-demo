package com.jiege.demo.interceptor;

import com.jiege.demo.common.ErrorCodeEnum;
import com.jiege.demo.common.UserContext;
import com.jiege.demo.exception.BusinessException;
import com.jiege.demo.service.UserPermissionCacheService;
import com.jiege.demo.utils.JwtUtil;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.security.SignatureException;
import java.util.Set;

/**
 * JWT认证拦截器
 *
 * 职责：
 * 1. 获取请求Token
 * 2. 校验Token合法性
 * 3. 解析用户ID
 * 4. 加载用户权限
 * 5. 保存到UserContext
 *
 * 后续PermissionInterceptor
 * 根据UserContext进行权限判断
 */
@Component
@RequiredArgsConstructor
public class LoginAuthInterceptor
        implements HandlerInterceptor {



    private final JwtUtil jwtUtil;


    private final UserPermissionCacheService
            userPermissionCacheService;



    /**
     * 请求进入Controller之前执行
     */
    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ){


        /**
         * 获取Authorization请求头
         */
        String token =
                request.getHeader(
                        "Authorization"
                );


        /**
         * 判断是否登录
         */
        if(token == null
                || token.isEmpty()){


            throw new BusinessException(
                    ErrorCodeEnum.NOT_LOGIN
            );

        }



        /**
         * 去除复制Token产生的空格、换行
         */
        token = token.trim();



        /**
         * 处理标准Bearer Token格式
         *
         * Authorization:
         * Bearer xxxxx.yyyyy.zzzzz
         */
        if(token.startsWith("Bearer ")){

            token =
                    token.substring(7);

        }



        try {


            /**
             * JWT解析获取用户ID
             */
            Long userId =
                    jwtUtil.getUserId(
                            token
                    );



            /**
             * 保存当前请求用户
             */
            UserContext.setUserId(
                    userId
            );



            /**
             * 从Redis获取权限
             */
            Set<String> permissions =
                    userPermissionCacheService
                            .getPermissions(
                                    userId
                            );



            /**
             * 保存当前用户权限
             */
            UserContext.setPermissions(
                    permissions
            );



        }catch(ExpiredJwtException e){


            throw new BusinessException(
                    ErrorCodeEnum.TOKEN_EXPIRED
            );


        }catch(MalformedJwtException e){


            throw new BusinessException(
                    ErrorCodeEnum.TOKEN_INVALID
            );


        }


        return true;

    }



    /**
     * 请求完成后清理ThreadLocal
     *
     * 防止线程复用导致用户数据污染
     */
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
