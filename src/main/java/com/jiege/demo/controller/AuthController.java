package com.jiege.demo.controller;

import com.jiege.demo.common.Result;
import com.jiege.demo.dto.LoginDTO;
import com.jiege.demo.service.AuthService;
import com.jiege.demo.vo.LoginVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public Result<LoginVO> login(@Valid
                                 @RequestBody LoginDTO dto
    ) {
        LoginVO vo =
                authService.login(dto);


        return Result.success(vo);
    }
}
