package com.jiege.demo.vo;

import lombok.Data;
/**
 * 用户信息返回对象（View Object）
 *
 * <p>用于向前端返回用户数据，
 * 不包含密码等敏感字段。</p>
 *
 * 后续如有需要，可继续扩展角色名称、
 * 部门名称等展示字段。
 *
 * @author JieGe
 */
@Data
public class UserVO {


    private Long id;


    private String username;


    private Integer age;


    private String email;
    /**
     * 用户状态
     * 1：启用
     * 0：禁用
     */
    private Integer status;
}
