package com.anas.counsellingNew.auth.service;


import com.anas.counsellingNew.auth.dto.LoginRequest;
import com.anas.counsellingNew.auth.dto.LoginResponse;
import com.anas.counsellingNew.auth.entity.User;
import lombok.extern.java.Log;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.nio.charset.StandardCharsets;

@Service
public class AuthService {

    @Autowired
    private JWTService jwtService;

    @Autowired
    private AuthenticationManager authManager;

    public LoginResponse verifyUser(LoginRequest dto) throws AuthenticationException {

            Authentication auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(),dto.getPassword()));
            if(auth.isAuthenticated()){
                User user = ((UserPrinciple)auth.getPrincipal()).getUser();
                LoginResponse response = new LoginResponse(jwtService.generateToken(dto.getEmail()) ,"Bearer");
                return response;
            }else{
                throw new AuthenticationException("Authentication Problem");
            }
    }
}

