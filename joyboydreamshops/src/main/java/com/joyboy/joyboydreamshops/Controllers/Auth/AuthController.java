package com.joyboy.joyboydreamshops.Controllers.Auth;

import com.joyboy.joyboydreamshops.Request.LoginRequest;
import com.joyboy.joyboydreamshops.Response.JwtResponse;
import com.joyboy.joyboydreamshops.Security.Jwt.JwtUtils;
import com.joyboy.joyboydreamshops.Security.User.ShopUserDetails;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("${api.prefix}/auth")
public class AuthController {
    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtils jwtUtils;

//    public ResponseEntity<?> login (@Valid @RequestBody LoginRequest request){
//        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
//        SecurityContextHolder.getContext().setAuthentication(authentication);
//        String jwt = jwtUtils.generateTokenForUser(authentication);
//        ShopUserDetails userDetails = (ShopUserDetails) authentication.getPrincipal();
//        JwtResponse jwtResponse = new JwtResponse(userDetails.get)
//    }
}
