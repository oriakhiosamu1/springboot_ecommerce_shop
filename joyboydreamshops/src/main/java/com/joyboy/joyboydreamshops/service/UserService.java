package com.joyboy.joyboydreamshops.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.joyboy.joyboydreamshops.Repository.UserRepository;
import com.joyboy.joyboydreamshops.Request.CreateUserRequest;
import com.joyboy.joyboydreamshops.Request.UpdateUserRequest;
import com.joyboy.joyboydreamshops.model.User;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements IUserService {
    private final UserRepository userRepository;

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

    @Override
    public User createUser(CreateUserRequest request) {
        return Optional.of(request).filter(user -> !userRepository.existsByEmail(request.getEmail()))
                .map(r -> {
                    User user = new User();
                    user.setFirstName(r.getFirstName());
                    user.setLastName(r.getLastName());
                    user.setEmail(r.getEmail());
                    user.setPassword(r.getPassword());
                    return user;
                })
                .map(userRepository::save)
                .orElseThrow(() -> new RuntimeException("User already exists"));
    }

    @Override
    public User updateUser(Long id, UpdateUserRequest request) {
        User user = userRepository.findById(id).map(existingUser -> {
            existingUser.setFirstName(request.getFirstName());
            existingUser.setLastName(request.getLastName());
            return userRepository.save(existingUser);
        }).orElseThrow(() -> new RuntimeException("User not found"));

        return user;
    }

    @Override
    public void deleteUser(Long id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        userRepository.delete(user);
    }

}
