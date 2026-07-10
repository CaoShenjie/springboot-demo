package com.jiege.demo.entity;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class User {
    private Long id;
    @Schema(description = "用户名")
    @NotBlank(message = "用户名不能为空！")
    private String username;

    @Schema(description = "年龄")
    @Max(value = 100,message = "年龄不能大于100岁！")
    @Min(value = 1,message = "年龄不能小于1岁！")
    private Integer age;

    @Email(message = "邮箱格式错误！")
    private String email;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}
