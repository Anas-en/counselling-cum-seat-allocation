package com.anas.counsellingNew.auth.dto;


import com.anas.counsellingNew.common.enums.UserRole;
import com.anas.counsellingNew.common.enums.UserStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

public record LoginResponse(
        String accessToken,
        String tokenType
) {}