package com.jiege.demo.common;

import lombok.Getter;

/**
 * 用户状态枚举
 *
 * 用于控制用户是否可以登录系统
 */
@Getter
public enum UserStatusEnum {


    /**
     * 正常状态
     */
    ENABLE(
            1,
            "正常"
    ),


    /**
     * 禁用状态
     */
    DISABLE(
            0,
            "禁用"
    );


    private final Integer code;


    private final String desc;



    UserStatusEnum(
            Integer code,
            String desc
    ){

        this.code = code;

        this.desc = desc;

    }

}
