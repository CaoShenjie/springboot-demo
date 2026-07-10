package com.jiege.demo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jiege.demo.dto.UserAddDTO;
import com.jiege.demo.dto.UserPageDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.mapper.UserMapper;
import com.jiege.demo.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
public interface UserService {

    List<UserVO> list();

    Page<UserVO> page(UserPageDTO dto);

    boolean add(UserAddDTO
                userAddDTO);

    boolean update(User user);

    boolean delete(Long id);
}
