package com.jiege.demo.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

/**
 * 新增用户请求对象（DTO）
 *
 * 功能：
 * 1. 接收前端新增用户请求
 * 2. 参数校验
 * 3. 与数据库实体解耦
 *
 * 注意：
 * Controller 不建议直接接收 Entity，
 * 应使用 DTO 接收请求参数。
 */
@Data
public class UserAddDTO {


    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    @Size(max = 50, message = "用户名长度不能超过50位")
    private String username;

    /**
     * 登录密码
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 6, max = 20, message = "密码长度应为6~20位")
    private String password;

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
     * 1：启用
     * 0：禁用
     */
    @NotNull(message = "状态不能为空")
    private Integer status;

}
