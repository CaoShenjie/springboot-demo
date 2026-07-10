package com.jiege.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jiege.demo.dto.UserAddDTO;
import com.jiege.demo.dto.UserPageDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.mapper.UserMapper;
import com.jiege.demo.service.UserService;
import com.jiege.demo.vo.UserVO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private static final Logger log =
            LoggerFactory.getLogger(UserServiceImpl.class);
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<UserVO> list() {
        List<User> userList = userMapper.selectList(null);
        List<UserVO> userVOList = new ArrayList<>();
        if (userList == null || userList.isEmpty()) {
            return Collections.emptyList();
        }
        for (User user : userList) {
            UserVO vo = new UserVO();
            vo.setId(user.getId());
            vo.setUsername(user.getUsername());
            vo.setAge(user.getAge());
            vo.setEmail(user.getEmail());
            userVOList.add(vo);
        }
        return userVOList;
    }

    @Override
    public Page<UserVO> page(UserPageDTO dto) {
        //模糊查询
        LambdaQueryWrapper<User> wrapper =new LambdaQueryWrapper<>();
        if (StringUtils.hasText(dto.getUsername())) {
            wrapper.like(User::getUsername, dto.getUsername());
        }
        if (dto.getAgeMin() != null) {
            wrapper.ge(User::getAge, dto.getAgeMin());
        }

        if (dto.getAgeMax() != null) {
            wrapper.le(User::getAge, dto.getAgeMax());
        }
        if (StringUtils.hasText(dto.getEmail())) {
            wrapper.like(User::getEmail, dto.getEmail());
        }
        Page<User> page =
                new Page<>(
                        dto.getPage(),
                        dto.getSize()
                );

        wrapper.orderByDesc(User::getId);
        Page<User> userPage =
                userMapper.selectPage(page, wrapper);

        Page<UserVO> result =
                new Page<>();


        result.setCurrent(
                userPage.getCurrent()
        );


        result.setSize(
                userPage.getSize()
        );


        result.setTotal(
                userPage.getTotal()
        );


        List<UserVO> records =
                new ArrayList<>();


        for(User user:userPage.getRecords()){


            UserVO vo = new UserVO();


            vo.setId(user.getId());

            vo.setUsername(user.getUsername());

            vo.setAge(user.getAge());

            vo.setEmail(user.getEmail());


            records.add(vo);

        }


        result.setRecords(records);

        return result;
    }

    @Override
    public boolean add(UserAddDTO userAddDTO) {
        log.info("新增用户，用户名：{}", userAddDTO.getUsername());

        User user = new User();

        user.setUsername(userAddDTO.getUsername());

        user.setAge(userAddDTO.getAge());

        user.setEmail(userAddDTO.getEmail());

        return userMapper.insert(user) > 0;
    }

    @Override
    public boolean update(User user) {
        return userMapper.updateById(user) > 0;
    }

    @Override
    public boolean delete(Long id) {
        return userMapper.deleteById(id) > 0;
    }
}
