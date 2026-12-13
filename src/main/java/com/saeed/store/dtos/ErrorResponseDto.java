package com.saeed.store.dtos;

import java.time.LocalDateTime;
import java.util.Map;

public record ErrorResponseDto(
        int status,
        String error,
        String message,
        Map<String, String> fields,
        LocalDateTime timestamp
) {
}
