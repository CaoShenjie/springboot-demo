package com.jiege.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class UserAddDTO {


    @NotBlank(message = "用户名不能为空")
    private String username;


    @Min(value = 1,message = "年龄不能小于1")
    @Max(value = 120,message = "年龄不能超过120")
    private Integer age;


    @Email(message = "邮箱格式错误")
    private String email;

}
