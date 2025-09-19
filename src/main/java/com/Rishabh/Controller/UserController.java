package com.Rishabh.Controller;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Service.UserService;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping("/profile")
    public ResponseEntity<UserDto> getUserProfile(
            @RequestHeader("Authorization") String jwt
    ) throws UserException {
        User userFromJwtToken = this.userService.getUserFromJwtToken(jwt);
        return new ResponseEntity<UserDto>(UserMapper.toDto(userFromJwtToken), HttpStatus.ACCEPTED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(
            @RequestHeader("Authorization") String jwt,
            @PathVariable("id")Long id
            ) throws UserException {
     User user = this.userService.getUserById(id);

     return new ResponseEntity<UserDto>(UserMapper.toDto(user) , HttpStatus.FOUND);
    }

}
