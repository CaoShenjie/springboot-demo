package com.jiege.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/redis")
@RequiredArgsConstructor
public class RedisController {


    private final RedisTemplate<String,Object> redisTemplate;


    @GetMapping("/set")
    public String set(){

        redisTemplate.opsForValue()
                .set(
                        "username",
                        "jiege"
                );

        return "success";
    }


    @GetMapping("/get")
    public Object get(){

        return redisTemplate.opsForValue()
                .get("username");
    }

}