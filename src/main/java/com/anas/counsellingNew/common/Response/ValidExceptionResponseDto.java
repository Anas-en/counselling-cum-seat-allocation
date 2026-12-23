package com.anas.counsellingNew.common.Response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.Map;


@Getter
@Setter
@AllArgsConstructor
public class ValidExceptionResponseDto {
    private Instant timestamp;
    private int status;
    private String error;
    private String message;
    private String path;
    private Map<String , String> fieldError;
}
