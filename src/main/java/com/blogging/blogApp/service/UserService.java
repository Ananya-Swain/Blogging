package com.blogging.blogApp.service;

import com.blogging.blogApp.entity.User;

public interface UserService {

    User registerUser(User user);

    User loginUser(String email, String password);
}
