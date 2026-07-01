package com.antiragging.controller;

import com.antiragging.dto.LoginDto;
import com.antiragging.dto.LoginResponse;
import com.antiragging.dto.UserDto;
import com.antiragging.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public UserDto register(@RequestBody UserDto dto) {
        return service.register(dto);
    }
    
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginDto dto) {
        return service.login(dto);
    }
    
}