package com.jiege.demo.interceptor;

import com.jiege.demo.annotation.RequirePermission;
import com.jiege.demo.common.ErrorCodeEnum;
import com.jiege.demo.common.UserContext;
import com.jiege.demo.exception.BusinessException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class PermissionInterceptor
        implements HandlerInterceptor {



    @Override
    public boolean preHandle(
            HttpServletRequest request,
            HttpServletResponse response,
            Object handler
    ){



        /**
         * 判断是否Controller方法
         */
        if(!(handler instanceof HandlerMethod)){

            return true;

        }



        HandlerMethod handlerMethod =
                (HandlerMethod) handler;



        /**
         * 获取权限注解
         */
        RequirePermission annotation =
                handlerMethod
                        .getMethodAnnotation(
                                RequirePermission.class
                        );



        /**
         * 没有权限要求，直接放行
         */
        if(annotation == null){

            return true;

        }



        /**
         * 获取权限编码
         */
        String permission =
                annotation.value();



        /**
         * 判断当前用户权限
         */
        boolean hasPermission =
                UserContext
                        .hasPermission(
                                permission
                        );



        if(!hasPermission){


            throw new BusinessException(
                    ErrorCodeEnum.NO_PERMISSION

            );


        }



        return true;

    }


}
