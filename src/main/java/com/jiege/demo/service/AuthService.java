package com.jiege.demo.service;

import com.jiege.demo.dto.LoginDTO;
import com.jiege.demo.vo.LoginVO;

public interface AuthService {
    LoginVO login(
            LoginDTO dto
    );
}
