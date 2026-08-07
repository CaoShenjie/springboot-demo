package com.jiege.demo.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.util.Date;

@Component
public class JwtUtil {


    /**
     * token有效时间
     * 2小时
     */
    private static final long EXPIRATION_TIME =
            1000 * 60 * 60 * 2;


    /**
     * 密钥
     * <p>
     * 实际项目应该放配置文件
     */
    private static final String SECRET =
            "jiege-springboot-demo-jwt-secret-key-2026";


    private SecretKey getKey() {

        return Keys.hmacShaKeyFor(
                SECRET.getBytes()
        );

    }


    /**
     * 创建Token
     */
    public String generateToken(
            Long userId,
            String username
    ) {

        return Jwts.builder()

                // 用户信息
                .subject(username)

                // 自定义数据
                .claim(
                        "userId",
                        userId
                )


                // 创建时间
                .issuedAt(
                        new Date()
                )


                // 过期时间
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                        + EXPIRATION_TIME)
                )


                // 签名
                .signWith(
                        getKey()
                )


                .compact();

    }


    /**
     * 解析Token
     */
    public Claims parseToken(
            String token
    ) {

        return Jwts.parser()

                .verifyWith(
                        getKey()
                )

                .build()

                .parseSignedClaims(token)

                .getPayload();

    }


    /**
     * 获取用户ID
     */
    public Long getUserId(
            String token
    ) {

        Claims claims =
                parseToken(token);


        return claims.get(
                "userId",
                Long.class
        );

    }


    /**
     * 获取用户名
     */
    public String getUsername(
            String token
    ) {

        return parseToken(token)
                .getSubject();

    }


}
