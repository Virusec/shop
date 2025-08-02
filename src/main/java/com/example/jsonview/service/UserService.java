package com.example.jsonview.service;

import com.example.jsonview.model.dto.UserDetailDto;
import com.example.jsonview.model.dto.UserDto;

import java.util.List;

/**
 * @author Anatoliy Shikin
 */
public interface UserService {
    List<UserDto> findAll();

    UserDetailDto findByEmail(String email);

    UserDto create(UserDto userDto);

    UserDto update(String email, UserDto userDto);

    void delete(String email);
}
