package com.anas.counsellingNew.common.Response;

import java.time.Instant;

public record ExceptionResponseDto(
        Instant timestamp,
        int Status,
        String error,
        String message,
        String path
) {
}
