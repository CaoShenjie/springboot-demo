package com.jiege.demo.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
public class LoginVO {
    /**
     * 用户名
     */
    private String username;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * JWT Token
     */
    private String token;

    /**
     * 角色
     */
    private List<String> roles;

    /**
     * 权限
     */
    //private List<String> permissions;
    private Set<String> permissions;
    public LoginVO() {

    }
}
