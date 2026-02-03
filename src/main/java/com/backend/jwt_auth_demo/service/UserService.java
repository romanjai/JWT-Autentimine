package com.backend.jwt_auth_demo.service;

import com.backend.jwt_auth_demo.entity.User;

public interface UserService {

    void updateLastLogin(String userName);


    User saveUser(User user);
}