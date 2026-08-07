package com.jiege.demo.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.jiege.demo.common.ErrorCodeEnum;
import com.jiege.demo.common.UserContext;
import com.jiege.demo.dto.UserAddDTO;
import com.jiege.demo.dto.UserPageDTO;
import com.jiege.demo.dto.UserUpdateDTO;
import com.jiege.demo.entity.User;
import com.jiege.demo.exception.BusinessException;
import com.jiege.demo.mapper.UserMapper;
import com.jiege.demo.service.UserService;
import com.jiege.demo.vo.UserVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    /*private static final Logger log =
            LoggerFactory.getLogger(UserServiceImpl.class);*/
    private final BCryptPasswordEncoder passwordEncoder;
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

        return getUserVOPage(userPage);
    }

    private static @NonNull Page<UserVO> getUserVOPage(Page<User> userPage) {
        Page<UserVO> result =
                new Page<>(
                        userPage.getCurrent(),
                        userPage.getSize(),
                        userPage.getTotal()
                );


        List<UserVO> records =
                new ArrayList<>();


        for(User user: userPage.getRecords()){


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
    /**
     * 新增用户
     *
     * 功能：
     * 1. 校验用户名是否重复
     * 2. BCrypt 加密密码
     * 3. 保存用户
     *
     * @param userAddDTO 新增用户请求对象
     */
    @Override
    public boolean add(UserAddDTO userAddDTO) {
        log.info("新增用户，用户名：{}", userAddDTO.getUsername());

        // ==========================
        // 1. 校验用户名是否已存在
        // ==========================
        LambdaQueryWrapper<User> wrapper = Wrappers.lambdaQuery();

        wrapper.eq(User::getUsername, userAddDTO.getUsername());

        Long count = userMapper.selectCount(wrapper);

        if (count > 0) {
            throw new BusinessException(ErrorCodeEnum.USER_EXIST);
        }

        // ==========================
        // 2. DTO 转 Entity
        // ==========================
        User user = new User();

        BeanUtils.copyProperties(userAddDTO, user);

        // ==========================
        // 3. BCrypt 加密密码
        // ==========================
        user.setPassword(
                passwordEncoder.encode(userAddDTO.getPassword())
        );

        // ==========================
        // 4. 保存用户
        // ==========================
        /*
        User user = new User();

        user.setUsername(userAddDTO.getUsername());

        user.setAge(userAddDTO.getAge());

        user.setEmail(userAddDTO.getEmail());*/

        return userMapper.insert(user) > 0;
    }

    @Override
    public Page<UserVO> page(Long pageNum, Long pageSize, String username) {
        Page<User> page =
                new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<User> wrapper =
                Wrappers.lambdaQuery();
        // 如果 username 为 null 或空字符串或字符串 "null"，都当作不传条件
        if (StringUtils.hasText(username) && !"null".equals(username)) {
            wrapper.like(
                    User::getUsername,
                    username
            );
        }
        userMapper.selectPage(
                page,
                wrapper
        );
        Page<UserVO> voPage =
                new Page<>(
                        page.getCurrent(),
                        page.getSize(),
                        page.getTotal()
                );
        List<UserVO> list =
                page.getRecords()
                        .stream()
                        .map(user -> {

                            UserVO vo =
                                    new UserVO();

                            BeanUtils.copyProperties(
                                    user,
                                    vo
                            );

                            return vo;

                        })
                        .toList();
        voPage.setRecords(list);
        return voPage;
    }

    @Override
    public boolean update(User user) {
        return userMapper.updateById(user) > 0;
    }

    /**
     * 修改用户信息
     *
     * 功能：
     * 1. 判断用户是否存在
     * 2. 更新年龄、邮箱、状态
     *
     * @param dto 修改用户请求对象
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean update(UserUpdateDTO dto) {
        // =========================
        // 1. 查询用户是否存在
        // =========================
        User user = userMapper.selectById(dto.getId());

        if (user == null) {
            throw new BusinessException(ErrorCodeEnum.USER_NOT_EXIST);
        }
        // =========================
        // 2. 保证邮箱唯一性
        // =========================
        LambdaQueryWrapper<User> wrapper =
                Wrappers.lambdaQuery();

        wrapper.eq(
                User::getEmail,
                dto.getEmail()
        ).ne(
                User::getId,
                dto.getId()
        );

        Long count =
                userMapper.selectCount(wrapper);

        if (count > 0) {

            throw new BusinessException(
                    ErrorCodeEnum.EMAIL_EXIST
            );

        }

        // =========================
        // 3. 更新允许修改的字段
        // =========================
        user.setAge(dto.getAge());

        user.setEmail(dto.getEmail());

        user.setStatus(dto.getStatus());


        // =========================
        // 4. 更新数据库
        // =========================
        int rows = userMapper.updateById(user);

        if (rows == 0) {
            throw new BusinessException(
                    ErrorCodeEnum.UPDATE_FAILED
            );
        }
        log.info(
                "修改用户：id={}, operator={}",
                dto.getId(),
                UserContext.getUserId()
        );
        return true;
    }

    @Override
    public boolean delete(Long id) {
        return userMapper.deleteById(id) > 0;
    }
}
