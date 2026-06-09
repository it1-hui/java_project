package com.example.classroom.service.impl;

import com.example.classroom.dto.LoginDTO;
import com.example.classroom.entity.User;
import com.example.classroom.exception.BusinessException;
import com.example.classroom.mapper.UserMapper;
import com.example.classroom.service.UserService;
import com.example.classroom.vo.LoginVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public LoginVO login(LoginDTO dto) {
        User user = userMapper.selectByUsername(dto.getUsername());
        if (user == null || user.getStatus() == null || user.getStatus() != 1) {
            throw new BusinessException("用户不存在或已禁用");
        }
        if (!user.getPassword().equals(dto.getPassword())) {
            throw new BusinessException("用户名或密码错误");
        }
        LoginVO vo = new LoginVO();
        vo.setUserId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setRealName(user.getRealName());
        vo.setRole(user.getRole());
        vo.setToken(UUID.randomUUID().toString().replace("-", ""));
        return vo;
    }

    @Override
    public List<User> list(String role, String keyword) {
        return userMapper.selectList(role, keyword);
    }

    @Override
    @Transactional
    public void save(User user) {
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            throw new BusinessException("用户名已存在");
        }
        if (user.getStatus() == null) {
            user.setStatus(1);
        }
        userMapper.insert(user);
    }

    @Override
    @Transactional
    public void update(User user) {
        userMapper.update(user);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        userMapper.deleteById(id);
    }
}
