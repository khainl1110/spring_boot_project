package com.khainl.ApiUserService.users.service;

import com.khainl.ApiUserService.users.shared.UserDto;

public interface UsersService {
    UserDto createUser(UserDto userDetails);
}
