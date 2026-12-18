package com.anas.counsellingNew.auth.dto;

import lombok.*;

@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@Builder
public class ApiErrorRes {
    private String status;
    private String message;
}
