package com.gkfcsolution.springboot_usermanagement.service;

import com.gkfcsolution.springboot_usermanagement.dto.UserDto;

public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto getUserById(Long id);
}
