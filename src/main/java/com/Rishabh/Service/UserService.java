package com.Rishabh.Service;

import com.Rishabh.Entity.User;
import com.Rishabh.exception.UserException;

import java.util.List;


public interface UserService {

    User getUserFromJwtToken(String token) throws UserException;
    User getCurrentUser() throws UserException;
    User getUserByEmail(String email) throws UserException;
    User getUserById(Long id) throws UserException;
    List<User> getAllUser();

}
