package com.jiege.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jiege.demo.common.Result;
import com.jiege.demo.dto.UserAddDTO;
import com.jiege.demo.dto.UserPageDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.service.UserService;
import com.jiege.demo.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "用户管理")
@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "查询用户列表")
    @GetMapping("/list")
    public Result<List<UserVO>> userList() {
        return Result.success(userService.list());
    }

    @Operation(summary = "分页查询用户列表")
    @GetMapping("/page")
    public Result<Page<UserVO>> page(
            UserPageDTO dto
    ){

        return Result.success(
                userService.page(dto)
        );

    }

    @Operation(summary = "新增用户")
    @PostMapping("/add")
    public Result<Boolean> add(@Valid @RequestBody UserAddDTO userAddDTO) {
        return Result.success(userService.add(userAddDTO));
    }

    @Operation(summary = "更新用户")
    @PostMapping("/update")
    public Result<Boolean> update(@Valid @RequestBody User user) {
        return Result.success(userService.update(user));
    }

    @Operation(summary = "根据id删除用户")
    @PostMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(userService.delete(id));
    }
}
