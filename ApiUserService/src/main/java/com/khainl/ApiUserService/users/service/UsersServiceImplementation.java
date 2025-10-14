package com.khainl.ApiUserService.users.service;

import java.util.UUID;

import com.khainl.ApiUserService.users.shared.UserDto;

public class UsersServiceImplementation implements UsersService {
    @Override
    public UserDto createUser(UserDto userDetails) {
        userDetails.setUserId(UUID.randomUUID().toString());
        
        return userDetails;
    }
    
}
