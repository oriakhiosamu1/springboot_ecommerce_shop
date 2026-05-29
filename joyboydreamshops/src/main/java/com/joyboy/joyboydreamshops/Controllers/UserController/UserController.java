package com.joyboy.joyboydreamshops.Controllers.UserController;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.joyboy.joyboydreamshops.Request.CreateUserRequest;
import com.joyboy.joyboydreamshops.Request.UpdateUserRequest;
import com.joyboy.joyboydreamshops.Response.ApiResponse;
import com.joyboy.joyboydreamshops.model.User;
import com.joyboy.joyboydreamshops.service.IUserService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("${api.prefix}/users")
@RequiredArgsConstructor
public class UserController {

    private final IUserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse> getUserById(@PathVariable Long userId){
        try {
            User user = userService.getUserById(userId);
            return ResponseEntity.ok().body(new ApiResponse("User retrieved!", user));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(new ApiResponse("Failed to retrieve user: " + e.getMessage(), null));    
        }
    }

    @PostMapping("/store")
    public ResponseEntity<ApiResponse> createUser(@RequestBody CreateUserRequest request){
        try{
            User user = userService.createUser(request);
            return ResponseEntity.ok().body(new ApiResponse("User created!", user));
        }catch (Exception e){
            return ResponseEntity.status(500).body(new ApiResponse("Failed to create user: " + e.getMessage(), null));
        }
    }

    @PutMapping("/{userId}/update")
    public ResponseEntity<ApiResponse> updateUser(@RequestBody UpdateUserRequest request, @PathVariable Long userId){
        try{
            User user = userService.updateUser(userId, request);
            return ResponseEntity.ok().body(new ApiResponse("User updated!", user));
        }catch (Exception e){
            return ResponseEntity.status(500).body(new ApiResponse("Failed to update user: " + e.getMessage(), null));
        }
    }

    @DeleteMapping("/{userId}/delete")
    public ResponseEntity<ApiResponse> deleteUser(@PathVariable Long userId){
        try{
            userService.deleteUser(userId);
            return ResponseEntity.ok().body(new ApiResponse("User deleted!", null));
        }catch (Exception e){
            return ResponseEntity.status(500).body(new ApiResponse("Failed to delete user: " + e.getMessage(), null));
        }
    }

}
