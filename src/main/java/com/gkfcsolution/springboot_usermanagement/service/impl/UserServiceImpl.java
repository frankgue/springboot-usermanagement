package com.gkfcsolution.springboot_usermanagement.service.impl;
import com.gkfcsolution.springboot_usermanagement.mapper.UserMapper;
import com.gkfcsolution.springboot_usermanagement.repository.UserRepository;
import com.gkfcsolution.springboot_usermanagement.service.UserService;

import org.springframework.stereotype.Service;

import com.gkfcsolution.springboot_usermanagement.dto.UserDto;
import com.gkfcsolution.springboot_usermanagement.entity.User;
import com.gkfcsolution.springboot_usermanagement.exception.ResourceNotFoundException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserDto createUser(UserDto userDto) {
            User user = userMapper.toEntity(userDto);
            User savedUser = userRepository.save(user);
        log.info("User created: {}", savedUser);
        return userMapper.toDto(savedUser);
    }


    @Override
    public UserDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toDto(user);
    }

}
