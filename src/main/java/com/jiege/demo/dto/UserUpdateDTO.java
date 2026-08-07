package com.jiege.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 修改用户请求对象
 *
 * <p>说明：
 * 1. 用户名作为登录账号，不允许修改。
 * 2. 密码通过“重置密码”接口单独修改。
 * 3. 本接口只允许修改普通资料。
 *
 * @author JieGe
 */
@Data
public class UserUpdateDTO {

    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long id;

    /**
     * 年龄
     */
    @NotNull(message = "年龄不能为空")
    private Integer age;

    /**
     * 邮箱
     */
    @Email(message = "邮箱格式错误")
    private String email;

    /**
     * 用户状态
     * 1：正常
     * 0：禁用
     */
    @NotNull(message = "状态不能为空")
    private Integer status;

}
