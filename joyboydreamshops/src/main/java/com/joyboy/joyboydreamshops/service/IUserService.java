package com.joyboy.joyboydreamshops.service;

import com.joyboy.joyboydreamshops.Request.CreateUserRequest;
import com.joyboy.joyboydreamshops.Request.UpdateUserRequest;
import com.joyboy.joyboydreamshops.model.User;

public interface IUserService {
    User getUserById(Long id);
    User createUser(CreateUserRequest request);
    User updateUser(Long id, UpdateUserRequest request);
    void deleteUser(Long id);
}
