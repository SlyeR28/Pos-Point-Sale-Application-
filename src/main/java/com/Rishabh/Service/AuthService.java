package com.Rishabh.Service;

import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Payloads.response.AuthResponse;
import com.Rishabh.exception.UserException;


public interface AuthService {
    AuthResponse signup(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto) throws UserException;

}
