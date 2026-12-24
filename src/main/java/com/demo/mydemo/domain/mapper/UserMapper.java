package com.demo.mydemo.domain.mapper;

import org.mapstruct.Mapper;

import com.demo.mydemo.domain.dtos.UserDto;
import com.demo.mydemo.domain.entitties.User;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserDto toUserDto(User user);
}
