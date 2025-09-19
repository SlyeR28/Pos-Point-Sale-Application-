package com.Rishabh.mapper;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.UserDto;

public class UserMapper {
    public static UserDto toDto(User saveduser) {
        UserDto userDto = new UserDto();
        userDto.setId(saveduser.getId());
        userDto.setEmail(saveduser.getEmail());
        userDto.setRole(saveduser.getRole());
        userDto.setCreatedAt(saveduser.getCreatedAt());
        userDto.setUpdatedAt(saveduser.getUpdatedAt());
        userDto.setLastLogin(saveduser.getLastLogin());
        userDto.setPhone(saveduser.getPhone());
      return userDto;
    }
    public static User toEntity(UserDto dto){
        User createduser = new User();
        createduser.setEmail(dto.getEmail());
        createduser.setFullName(dto.getFullName());
        createduser.setRole(dto.getRole());
        createduser.setCreatedAt(dto.getCreatedAt());
        createduser.setUpdatedAt(dto.getUpdatedAt());
        createduser.setLastLogin(dto.getLastLogin());
        createduser.setPhone(dto.getPhone());
        createduser.setPassword(dto.getPassword());
        return createduser;
    }
}
