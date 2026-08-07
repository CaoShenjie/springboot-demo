package com.jiege.demo.filter;

import com.jiege.demo.common.UserContext;
import com.jiege.demo.service.UserPermissionService;
import com.jiege.demo.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter implements Filter {
    private final JwtUtil jwtUtil;

    /**
     * 用户权限服务
     */
    private final UserPermissionService userPermissionService;

    @Override
    public void doFilter(
            ServletRequest request,
            ServletResponse response,
            FilterChain chain
    )
            throws IOException, ServletException {



        HttpServletRequest req =
                (HttpServletRequest) request;


        HttpServletResponse resp =
                (HttpServletResponse) response;

        /*System.out.println("QueryString: " + req.getQueryString());
        System.out.println("ParameterValues: " + Arrays.toString(req.getParameterValues("username")));*/

        // 获取请求路径

        String uri =
                req.getRequestURI();



        /**
         * 登录接口放行
         */
        if(uri.equals("/auth/login")){
            chain.doFilter(request,response);

            return;

        }


        /**
         * 获取Header Token
         */
        String header =
                req.getHeader(
                        "Authorization"
                );



        if(!StringUtils.hasText(header)
                ||
                !header.startsWith("Bearer ")){

            resp.setStatus(401);

            resp.getWriter()
                    .write(
                            "Token不存在"
                    );

            return;

        }



        String token =
                header.substring(7);



        try{


            Claims claims =
                    jwtUtil.parseToken(token);



            Long userId =
                    claims.get(
                            "userId",
                            Long.class
                    );

            List<String> permissions =
                    userPermissionService
                            .getPermissionCodes(userId);

            /**
             * 保存当前用户ID
             */
            UserContext.setUserId(userId);
            /**
             * 保存当前用户权限
             */
            UserContext.setPermissions(
                    new HashSet<>(permissions)
            );

            chain.doFilter(
                    request,
                    response
            );


        }catch(Exception e){


            resp.setStatus(401);


            resp.getWriter()
                    .write(
                            "Token无效或过期"
                    );


        } finally {

            UserContext.clear();

        }


    }


}
