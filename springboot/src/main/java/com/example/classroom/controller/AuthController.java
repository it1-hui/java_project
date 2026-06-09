package com.example.classroom.controller;

import com.example.classroom.common.Result;
import com.example.classroom.dto.LoginDTO;
import com.example.classroom.service.UserService;
import com.example.classroom.vo.LoginVO;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/login")
    public Result<LoginVO> login(@Validated @RequestBody LoginDTO dto) {
        return Result.success(userService.login(dto));
    }
}
