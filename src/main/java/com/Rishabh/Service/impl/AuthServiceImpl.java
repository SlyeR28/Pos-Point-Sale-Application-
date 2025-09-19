package com.Rishabh.Service.impl;

import com.Rishabh.Entity.User;
import com.Rishabh.Payloads.dto.UserDto;
import com.Rishabh.Payloads.response.AuthResponse;
import com.Rishabh.Repository.UserRepo;
import com.Rishabh.Service.AuthService;
import com.Rishabh.config.JwtProvider;
import com.Rishabh.domain.UserRole;
import com.Rishabh.exception.UserException;
import com.Rishabh.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;

@RequiredArgsConstructor
@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final CustomUserImplementation customUserImplementation;

    @Override
    public AuthResponse login(UserDto userDto) throws UserException {
        String email = userDto.getEmail();
        String password = userDto.getPassword();
        Authentication authentication = authenicate(email , password);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        Collection<? extends GrantedAuthority> authorities = authentication.getAuthorities();
        String role = authorities.iterator().next().getAuthority();
        String jwt = this.jwtProvider.generateToken(authentication);
        User user = this.userRepo.findByEmail(email);

        user.setLastLogin(LocalDateTime.now());
        this.userRepo.save(user);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("login successfully");
        authResponse.setUser(UserMapper.toDto(user));

        return authResponse;
    }

    private Authentication authenicate(String email, String password) throws UserException {
        UserDetails userDetails = this.customUserImplementation.loadUserByUsername(email);

        if (userDetails == null){
            throw new UsernameNotFoundException("user not found with :" +userDetails.getUsername());
        }


        if(!passwordEncoder.matches(password , userDetails.getPassword())){
            throw new UserException("Password doesn't match");
        }

        return new UsernamePasswordAuthenticationToken(userDetails , null , userDetails.getAuthorities());
    }

    @Override
    public AuthResponse signup(UserDto userDto) throws UserException {
        User user = this.userRepo.findByEmail(userDto.getEmail());
        if(user != null){
            throw  new UserException("email id already registered !");
        }
        if(userDto.getRole().equals(UserRole.ROLE_ADMIN)){
            throw new UserException("Role admin is not allowed ! ");
        }
        User newuser = new User();
        newuser.setEmail(userDto.getEmail());
        newuser.setPassword(this.passwordEncoder.encode(userDto.getPassword()));
        newuser.setRole(userDto.getRole());
        newuser.setPhone(userDto.getPhone());
        newuser.setFullName(userDto.getFullName());
        newuser.setLastLogin(LocalDateTime.now());
        newuser.setCreatedAt(LocalDateTime.now());
        newuser.setUpdatedAt(LocalDateTime.now());

        User saveduser =  this.userRepo.save(newuser);
        Authentication authentication =
                new UsernamePasswordAuthenticationToken(userDto.getEmail() , userDto.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt = this.jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Registered Successfully");
        authResponse.setUser(UserMapper.toDto(saveduser));
        return authResponse;
    }
}
