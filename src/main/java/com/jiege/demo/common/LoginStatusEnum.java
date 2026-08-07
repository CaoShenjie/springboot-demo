package com.jiege.demo.common;

import lombok.Getter;

/**
 * 登录状态枚举
 */
@Getter
public enum LoginStatusEnum {


    /**
     * 登录失败
     */
    FAIL(
            0,
            "失败"
    ),


    /**
     * 登录成功
     */
    SUCCESS(
            1,
            "成功"
    );


    private final Integer code;


    private final String desc;



    LoginStatusEnum(
            Integer code,
            String desc
    ){

        this.code = code;

        this.desc = desc;

    }

}
