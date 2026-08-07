package com.jiege.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jiege.demo.annotation.RequirePermission;
import com.jiege.demo.common.Result;
import com.jiege.demo.common.UserContext;
import com.jiege.demo.dto.UserAddDTO;
import com.jiege.demo.dto.UserPageDTO;
import com.jiege.demo.dto.UserUpdateDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.service.UserService;
import com.jiege.demo.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;


@Tag(name = "用户管理")
@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @Operation(summary = "查询用户列表")
    @GetMapping("/list")
    @RequirePermission("user:list")
    public Result<List<UserVO>> userList() {
        return Result.success(userService.list());
    }

    /*@Operation(summary = "分页查询用户列表")
    @GetMapping("/page")
    public Result<Page<UserVO>> page(
            UserPageDTO dto
    ){

        return Result.success(
                userService.page(dto)
        );

    }*/
    @Operation(summary = "分页查询用户列表")
    @GetMapping("/page")
    @RequirePermission("user:list")
    public Result<Page<UserVO>> page(
            @RequestParam(defaultValue = "1") Long pageNum,
            @RequestParam(defaultValue = "10") Long pageSize,
            @RequestParam(value = "username",required = false) String username
            //HttpServletRequest request
    ) {
       /* System.out.println("Request 实际类型: " + request.getClass().getName());
        // 打印所有请求参数
        System.out.println("===== 所有请求参数 =====");
        request.getParameterMap().forEach((key, value) -> {
            System.out.println(key + " = " + Arrays.toString(value));
        });
        System.out.println("===== 结束 =====");

        // 手动获取
        String username = request.getParameter("username");
        String pageNumStr = request.getParameter("pageNum");
        String pageSizeStr = request.getParameter("pageSize");
        System.out.println("手动获取 - username: " + username);
        System.out.println("手动获取 - pageNum: " + pageNumStr);
        System.out.println("手动获取 - pageSize: " + pageSizeStr);

        // 转换为 Long，调用 service
        Long pageNum = pageNumStr == null ? 1L : Long.parseLong(pageNumStr);
        Long pageSize = pageSizeStr == null ? 10L : Long.parseLong(pageSizeStr);*/
        System.out.println("username = " + username);
        log.info("pageNum={}, pageSize={}, username={}", pageNum, pageSize, username);
        return Result.success(
                userService.page(pageNum, pageSize, username)
        );
    }

    /*@Operation(summary = "新增用户")
    @PostMapping("/add")
    @RequirePermission("user:add")
    public Result<Boolean> add(@Valid @RequestBody UserAddDTO userAddDTO) {
        return Result.success(userService.add(userAddDTO));
    }*/

    /**
     * 新增用户
     *
     * @param dto 新增用户请求参数
     * @return 新增结果
     */
    @Operation(summary = "新增用户")
    @PostMapping("/add")
    @RequirePermission("user:add")
    public Result<Boolean> add(
            @Valid @RequestBody UserAddDTO dto) {
        return Result.success(userService.add(dto));
    }

    /*@Operation(summary = "更新用户")
    @PostMapping("/update")
    public Result<Boolean> update(@Valid @RequestBody User user) {
        return Result.success(userService.update(user));
    }*/
    /**
     * 修改用户
     *
     * @param dto 修改用户请求对象
     * @return 修改结果
     */
    @PutMapping("/update")
    @Operation(summary = "修改用户")
    public Result<Boolean> update(
            @Valid @RequestBody UserUpdateDTO dto) {
        return Result.success(userService.update(dto));
    }
    @Operation(summary = "根据id删除用户")
    @PostMapping("/delete/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        return Result.success(userService.delete(id));
    }


    @Operation(summary = "测试上下文")
    @GetMapping("/current")
    public Result<Long> current(){

        Long userId =
                UserContext.getUserId();

        return Result.success(userId);

    }

}
