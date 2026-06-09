package com.example.classroom.mapper;

import com.example.classroom.entity.User;
import org.apache.ibatis.annotations.Param;
import java.util.List;

public interface UserMapper {
    User selectByUsername(@Param("username") String username);
    User selectById(@Param("id") Long id);
    List<User> selectList(@Param("role") String role, @Param("keyword") String keyword);
    int insert(User user);
    int update(User user);
    int deleteById(@Param("id") Long id);
}
