package com.Rishabh.Payloads.response;

import com.Rishabh.Payloads.dto.UserDto;
import lombok.Data;

@Data
public class AuthResponse {
    private String jwt;
    private String message;
    private UserDto user;
}
