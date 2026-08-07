package com.jiege.demo.common;

import lombok.Getter;

@Getter
public enum ErrorCodeEnum {


    /**
     * 成功
     */
    SUCCESS(
            200,
            "操作成功"
    ),


    /**
     * 登录相关
     */
    LOGIN_ERROR(
            1001,
            "用户名或密码错误"
    ),


    TOKEN_INVALID(
            1002,
            "Token无效"
    ),


    NOT_LOGIN(
            1003,
            "用户未登录"
    ),
    /**
     * 权限
     */
    NO_PERMISSION(
            1004,
            "没有权限访问该接口"
    ),

    TOKEN_EXPIRED(
            1005,
            "Token已过期"
    ),
    /**
     * 系统异常
     */
    SYSTEM_ERROR(
            500,
            "系统异常"
    ),

    USER_DISABLED(
            1007,
            "用户已被禁用"
    ),
    ACCOUNT_LOCKED(
            1008,
            "账号已锁定，请稍后再试"
    ),
    USER_NOT_EXIST(
            1009,
            "用户不存在！"
    ),
    UPDATE_FAILED(1010,
            "更新失败！"
    ),
    EMAIL_EXIST(
            1011,
            "邮箱已存在!"
    ),
    USER_EXIST(
            1012,
            "用户名已存在!"
    );



    private final Integer code;


    private final String message;



    ErrorCodeEnum(
            Integer code,
            String message
    ){

        this.code = code;

        this.message = message;

    }


}
