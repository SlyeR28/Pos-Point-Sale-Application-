package com.Rishabh.Controller;

import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Payloads.response.AuthResponse;
import com.Rishabh.Service.AuthService;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final AuthService authService;

//auth/signup
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signUpHandler(@RequestBody  UserDto userDto) throws UserException {
        AuthResponse signup = this.authService.signup(userDto);
        return new ResponseEntity<AuthResponse>(signup , HttpStatus.ACCEPTED);
    }
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> logInHandler(@RequestBody  UserDto userDto) throws UserException {
        AuthResponse login = this.authService.login(userDto);
        return new ResponseEntity<AuthResponse>(login , HttpStatus.ACCEPTED);
    }

    

}
