package com.jiege.demo.controller;

import com.jiege.demo.annotation.RequirePermission;
import com.jiege.demo.common.Result;
import com.jiege.demo.common.UserContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {


    @GetMapping("/permission")
    public Result testPermission(){


        boolean result =
                UserContext.hasPermission(
                        "user:add"
                );


        return Result.success(result);

    }
    @GetMapping("/test")
    @RequirePermission("user:add")
    public Result test(){

        return Result.success();

    }

}
