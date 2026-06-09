package com.example.classroom.service;

import com.example.classroom.dto.LoginDTO;
import com.example.classroom.entity.User;
import com.example.classroom.vo.LoginVO;
import java.util.List;

public interface UserService {
    LoginVO login(LoginDTO dto);
    List<User> list(String role, String keyword);
    void save(User user);
    void update(User user);
    void delete(Long id);
}
