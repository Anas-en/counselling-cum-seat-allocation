package com.anas.counsellingNew.auth.dto;


public record RegisterUserDto(
        String email,
        String password,
        String name,
        String phoneNo
) {
}