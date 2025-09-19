package com.Rishabh.Service.impl;

import com.Rishabh.Entity.User;
import com.Rishabh.Repository.UserRepo;
import com.Rishabh.Service.UserService;
import com.Rishabh.config.JwtProvider;
import com.Rishabh.exception.UserException;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepo userRepo;
    private final JwtProvider jwtProvider;

    @Override
    public User getUserFromJwtToken(String token) throws UserException {
       String email = this.jwtProvider.getEmailFromToken(token);
        User userbyEmail = this.userRepo.findByEmail(email);
        if(userbyEmail == null){
            throw new UserException("user not found by this email :" +email);
        }
        return userbyEmail;
    }

    @Override
    public User getCurrentUser() throws UserException {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = this.userRepo.findByEmail(email);
        if(user == null){
            throw  new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserByEmail(String email) throws UserException {
        User user = this.userRepo.findByEmail(email);
        if(user == null){
            throw  new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserById(Long id) throws UserException {
       return this.userRepo.findById(id).orElseThrow(() -> new UserException("user not found with id"));
    }

    @Override
    public List<User> getAllUser() {

        return this.userRepo.findAll();
    }
}
