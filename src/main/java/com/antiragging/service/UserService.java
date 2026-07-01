package com.antiragging.service;

import com.antiragging.dto.LoginDto;
import com.antiragging.dto.LoginResponse;
import com.antiragging.dto.UserDto;

public interface UserService {
    UserDto register(UserDto dto);
    LoginResponse login(LoginDto dto);
}