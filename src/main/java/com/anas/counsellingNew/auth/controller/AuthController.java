package com.anas.counsellingNew.auth.controller;


import com.anas.counsellingNew.auth.dto.ApiErrorRes;
import com.anas.counsellingNew.auth.dto.LoginRequest;
import com.anas.counsellingNew.auth.dto.LoginResponse;
import com.anas.counsellingNew.auth.service.AuthService;
import com.anas.counsellingNew.common.Response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) throws AuthenticationException {
        try{
         LoginResponse body = authService.verifyUser(request);

         return ResponseEntity.status(HttpStatus.OK ).body(new ApiResponse<>(true , "Login Succefull",body));
        } catch (AuthenticationException e) {
            //yaha tak aya hi nhi
            return  ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(new ApiErrorRes("failed","username or password Incorrect"));
        }


    }
}
