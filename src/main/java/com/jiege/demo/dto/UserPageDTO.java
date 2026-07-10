package com.jiege.demo.dto;

import lombok.Data;

@Data
public class UserPageDTO {
    /**
     * 当前页
     */
    private Long page = 1L;
    /**
     * 每页数量
     */
    private Long size = 10L;
    /**
     * 用户名（模糊查询）
     */
    private String username;

    /**
     * 最小年龄
     */
    private Integer ageMin;

    /**
     * 最大年龄
     */
    private Integer ageMax;

    /**
     * 邮箱（模糊查询）
     */
    private String email;
}
